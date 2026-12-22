# Backend contract — specification only, not deployed

Required HTTPS endpoints:
- `POST /v1/session` — exchange a supported game identity token for a short-lived service token.
- `GET /v1/friends` — list accepted friends and presence.
- `POST /v1/friends/request` — `{ "friendName": "..." }`
- `POST /v1/friends/accept` — `{ "requestId": "..." }`
- `POST /v1/presence` — presence heartbeat.
- `POST /v1/invites` — `{ "target": "...", "worldMode": "singleplayer|multiplayer" }`
- `GET /v1/invites` — pending invites.
- `POST /v1/invites/{id}/accept` — allocate/join relay session.

Production requirements: approved OAuth flow; never collect Microsoft passwords; signed short-lived invite tickets; relay so home IPs are not exposed; rate limits, block/report controls, consent, privacy policy, and secure storage.
