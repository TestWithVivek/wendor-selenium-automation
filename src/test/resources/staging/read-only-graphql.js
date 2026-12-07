(stagingOrigin => {
    if (window.location.origin !== stagingOrigin) {
        return;
    }

    const fetchRequest = window.fetch;
    window.fetch = async function (input, options) {
        const request = input instanceof Request ? input : null;
        const method = options?.method ?? request?.method ?? "GET";
        if (method.toUpperCase() === "POST") {
            const body = options?.body ?? (request ? await request.clone().text() : null);
            let payload;
            try {
                payload = typeof body === "string" ? JSON.parse(body) : null;
            } catch {
                // Other browser requests can use different formats.
            }
            if (payload?.query !== undefined || payload?.extensions?.persistedQuery) {
                const query = typeof payload.query === "string" ? payload.query.trim() : "";
                if (!/^(query\b|\{)/.test(query) || /\bmutation\b/.test(query)) {
                    throw new TypeError("The read-only staging suite only sends GraphQL queries.");
                }
            }
        }
        return fetchRequest.call(this, input, options);
    };
})
