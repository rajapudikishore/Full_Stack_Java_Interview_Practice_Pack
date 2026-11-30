import { useRef, useState, type FormEvent } from "react";

// K24_BEGIN
export default function OrderForm({ accessToken }: { accessToken: string }) {
  const [productId, setProductId] = useState("");
  const [quantity, setQuantity] = useState("1");
  const [pending, setPending] = useState(false);
  const [message, setMessage] = useState("");
  const inFlight = useRef(false);
  const attempt = useRef<{ payload: string; key: string } | null>(null);

  async function submit(event: FormEvent<HTMLFormElement>) {
    event.preventDefault();
    if (inFlight.current) return;
    const n = Number(quantity);
    if (!/^[A-Z0-9_-]{1,64}$/.test(productId) ||
        !Number.isSafeInteger(n) || n < 1 || n > 2147483647) {
      setMessage("Enter a valid product code and positive integer quantity.");
      return;
    }
    const payload = JSON.stringify({ productId, quantity: n });
    if (!attempt.current || attempt.current.payload !== payload) {
      attempt.current = { payload, key: crypto.randomUUID() };
    }
    const key = attempt.current.key;
    inFlight.current = true;
    setPending(true);
    setMessage("");
    try {
      const response = await fetch("/orders", {
        method: "POST",
        headers: { "Content-Type": "application/json",
          "Authorization": `Bearer ${accessToken}`,
          "Idempotency-Key": key },
        body: payload
      });
      if (!response.ok) throw new Error(`Order failed (${response.status})`);
      const result: unknown = await response.json();
      if (typeof result !== "object" || result === null ||
          !("id" in result) || typeof result.id !== "string") {
        throw new Error("Unexpected order response");
      }
      setMessage(`Order ${result.id} accepted for processing.`);
      attempt.current = null;
      setProductId("");
      setQuantity("1");
    } catch (error) {
      // Preserve the key: a lost response may follow a committed order.
      setMessage((error instanceof Error ? error.message : "Request failed") +
        ". Retry unchanged details to reuse the same request key.");
    } finally {
      inFlight.current = false;
      setPending(false);
    }
  }
  return <form onSubmit={submit}>
    <label htmlFor="product">Product code</label>
    <input id="product" value={productId} disabled={pending} required
      onChange={e => setProductId(e.target.value)} />
    <label htmlFor="quantity">Quantity</label>
    <input id="quantity" type="number" min="1" step="1"
      value={quantity} disabled={pending} required
      onChange={e => setQuantity(e.target.value)} />
    <button disabled={pending} type="submit">
      {pending ? "Submitting..." : "Place order"}
    </button>
    <p role="status" aria-live="polite">{message}</p>
  </form>;
}
// K24_END
