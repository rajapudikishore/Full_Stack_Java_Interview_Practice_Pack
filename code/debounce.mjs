// K23_BEGIN
export function debounce(fn, delayMs) {
  if (typeof fn !== "function" || !Number.isFinite(delayMs) || delayMs < 0) {
    throw new TypeError("A function and nonnegative delay are required");
  }
  let timer;
  function wrapped(...args) {
    const receiver = this;
    clearTimeout(timer);
    timer = setTimeout(() => {
      timer = undefined;
      fn.apply(receiver, args);
    }, delayMs);
  }
  wrapped.cancel = () => { clearTimeout(timer); timer = undefined; };
  return wrapped;
}
// K23_END
