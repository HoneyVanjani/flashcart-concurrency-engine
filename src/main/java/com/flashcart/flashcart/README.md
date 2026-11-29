# ⚡ FlashCart — High-Concurrency Flash Sale Engine

A full-stack flash sale system built with **Java, Spring Boot, Spring Data JPA, MySQL, and JavaScript** designed to prevent inventory overselling during sudden traffic spikes.

## 🚀 Key Engineering Highlights
- **Race Condition Mitigation:** Uses JPA **Optimistic Locking (`@Version`)** and `@Transactional` boundaries so concurrent checkout requests never cause negative stock.
- **Waiting Room & Live Countdown:** Frontend enforces a pre-sale countdown timer before unlocking purchase endpoints.
- **Observability Dashboard:** Tracks real-time transaction outcomes (`SUCCESS`, `FAILED_SOLD_OUT`) with microsecond timestamps.

## 🧪 Concurrency Stress Test Proof
- Simulated **50 simultaneous `POST` checkout requests** at the exact same millisecond against 7 remaining items.
- **Result:** Exactly 7 orders succeeded, conflicting database updates rolled back cleanly via `@Transactional`, and stock stopped at `0` with zero overselling.

## 🛠️ Tech Stack
- **Backend:** Java 17, Spring Boot 3, Spring Web, Spring Data JPA, Lombok
- **Database:** MySQL
- **Frontend:** HTML5, CSS3, Vanilla JavaScript (Fetch API)
