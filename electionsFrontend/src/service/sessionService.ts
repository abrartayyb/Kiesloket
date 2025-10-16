// Required Frontend service session handler, as per JWT PowerPoint
// TODO: FIX

// A session service which extracts the token from the login response
// and manages its safe-keeping and reuse via browser sessionStorage (or localStorage).
// A (fetch-)interceptor which injects the token into the Authorization headers of outgoing requests.
//   Optional: traps 401 UnAuthorized errors in responses and redirects the user to the login page.
//   Optional: extracts fresh tokens from responses and saves them in the browser store.
