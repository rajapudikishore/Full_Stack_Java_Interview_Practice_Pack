import { useEffect, useState } from "react";

type Product = { id: string; name: string };
type SearchState = {
  query: string;
  status: "idle" | "loading" | "ready" | "error";
  items: Product[];
  error?: string;
};
function parseProducts(value: unknown): Product[] {
  if (!Array.isArray(value) || !value.every(item =>
    typeof item === "object" && item !== null &&
    typeof item.id === "string" && typeof item.name === "string")) {
    throw new Error("Unexpected response format");
  }
  return value as Product[];
}

// K22_BEGIN
export default function ProductSearch() {
  const [text, setText] = useState("");
  const query = text.trim();
  const [state, setState] = useState<SearchState>({
    query: "", status: "idle", items: []
  });
  const [retry, setRetry] = useState(0);

  useEffect(() => {
    let active = true;
    const controller = new AbortController();
    if (!query) {
      setState({ query, status: "idle", items: [] });
      return () => { active = false; controller.abort(); };
    }
    setState({ query, status: "loading", items: [] });
    const timer = setTimeout(async () => {
      try {
        const response = await fetch(
          `/api/products?q=${encodeURIComponent(query)}`,
          { signal: controller.signal, credentials: "same-origin" }
        );
        if (!response.ok) throw new Error(`Request failed (${response.status})`);
        const items = parseProducts(await response.json());
        if (active) setState({ query, status: "ready", items });
      } catch (error) {
        if (active && !controller.signal.aborted) {
          setState({ query, status: "error", items: [],
            error: error instanceof Error ? error.message : "Request failed" });
        }
      }
    }, 300);
    return () => {
      active = false;
      clearTimeout(timer);
      controller.abort();
    };
  }, [query, retry]);

  // Never render the previous query's rows for newly typed input.
  const current = state.query === query;
  return <section>
    <label htmlFor="product-search">Search products</label>
    <input id="product-search" value={text}
      onChange={event => setText(event.target.value)} />
    <p role="status" aria-live="polite">
      {!query ? "Type to search" : !current || state.status === "loading"
        ? "Searching..." : current && state.status === "ready"
        ? `${state.items.length} results` : ""}
    </p>
    {current && state.status === "error" && <div role="alert">
      <p>{state.error}</p>
      <button onClick={() => setRetry(n => n + 1)}>Retry</button>
    </div>}
    {current && state.status === "ready" && <ul>
      {state.items.map(item => <li key={item.id}>{item.name}</li>)}
    </ul>}
  </section>;
}
// K22_END
