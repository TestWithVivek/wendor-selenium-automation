(stagingOrigin => {
    if (window.location.origin !== stagingOrigin) {
        return;
    }

    const fetchRequest = window.fetch;
    window.fetch = async function (input, options) {
        const request = input instanceof Request ? input : null;
        const method = (options?.method ?? request?.method ?? "GET").toUpperCase();
        const target = new URL(request ? request.url : input, window.location.href);
        const vendorRequest = target.hostname.endsWith(".wendorapp.com");
        if (vendorRequest && !["GET", "HEAD", "OPTIONS"].includes(method)) {
            const body = options?.body ?? (request ? await request.clone().text() : null);
            let payload;
            try {
                payload = typeof body === "string" ? JSON.parse(body) : null;
            } catch {
                // The staging suite permits only JSON GraphQL reads for vendor writes.
            }
            const query = typeof payload?.query === "string" ? payload.query.trim() : "";
            if (method !== "POST" || !/^(query\b|\{)/.test(query) || /\bmutation\b/.test(query)) {
                throw new TypeError("The read-only staging suite blocked a vendor write request.");
            }
        }
        return fetchRequest.call(this, input, options);
    };
})
