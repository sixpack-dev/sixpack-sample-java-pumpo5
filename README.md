# Sixpack Java Pumpo5 REST sample

This sample publishes a Sixpack generator that performs an OAuth2 client-credentials
flow and then calls a REST endpoint through Pumpo5.

Unlike the plain Java REST sample, the HTTP request is not sent directly by the
local JVM. The local JVM starts a Pumpo5 `HttpApplication` session through
Selenoid, and the `pumpitup/driver8-universal` container performs the outbound
HTTP calls. In this setup Driver8 acts as the jump server: it runs inside the
Docker network where internal services are reachable, while your Java process
only needs access to Selenoid on `localhost:4444`.

## Getting Started

1. Sign up at https://app.sixpack.dev/.
2. Go to https://app.sixpack.dev/account/config and download the private key and certificate to `./config`.
3. Update `pom.xml` and set `sixpack.sdk.version` to your published/internal Java SDK version if needed.
4. Set the following environment variables:
   - `SIXPACK_ORGANIZATION` - your organization name.
   - `SIXPACK_AUTH_TOKEN` - token from the Sixpack settings page.
   - `SIXPACK_CLIENT_CERT_PATH=config/generator.pem` - path to the certificate.
   - `SIXPACK_CLIENT_KEY_PATH=config/generator.key` - path to the private key.
   - `SIXPACK_ENVIRONMENT` - any environment name you want this supplier to appear under.
   - `SIXPACK_URL=gen.sixpack.dev:443` - Sixpack server URL.
5. Start Selenoid, Selenoid UI, and the mock OAuth2 server:

   ```bash
   docker compose up -d
   ```

6. Run `ExampleSupplier`.
