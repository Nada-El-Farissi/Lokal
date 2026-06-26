# Lokal — MVP Backlog

AI-native travel companion for tourists, international students, and first-time visitors.

## Architecture

- **Frontend**: Next.js 15 (App Router), React, TypeScript, Tailwind, shadcn/ui, Framer Motion
- **Backend**: Next.js API Routes (streaming AI, tool execution, maps proxy)
- **AI**: OpenAI Responses API with tool calling + streaming
- **Auth**: Clerk
- **Data**: Supabase (user preferences, conversation context)
- **Maps**: Google Maps Platform (Places, Directions, Maps JS)
- **Default city**: The Hague, Netherlands (demo sample data only; live mode is worldwide)

---

## Slice 1 — Project foundation
- [x] Scaffold Next.js app in `web/` with strict TypeScript, Tailwind, App Router
- [x] Install shadcn/ui, Framer Motion, theme (dark-first premium design tokens)
- [x] Root layout, fonts, metadata, error boundary shell
- [x] `.env.example` with all required keys documented

## Slice 2 — Design system & shell UI
- [x] Reusable layout: top nav (desktop), bottom nav (mobile), glassmorphism panels
- [x] Loading skeletons, empty states, page transitions
- [x] Suggested prompt chips component

## Slice 3 — Clerk authentication
- [x] Clerk provider + middleware (protect chat/settings)
- [x] Sign-in / sign-up pages matching brand
- [x] User button in navigation

## Slice 4 — Supabase user preferences
- [x] Supabase client + types
- [x] `user_preferences` table migration SQL
- [x] Settings page: budget, interests, walking preference, food prefs
- [x] API route to load/save preferences; inject into AI context

## Slice 5 — Google Maps services
- [x] Server-side Places/Directions/Geocoding service wrappers
- [x] API routes for directions, nearby search, geocode (key stays server-side)
- [x] Map panel component with current location, destination, route polyline
- [x] Lazy-load Maps JS API

## Slice 6 — AI tools layer
- [x] Modular system prompts (persona, city context, tool-use rules)
- [x] Tools: `searchNearby`, `getDirections`, `findRestaurants`, `recommendAttractions`, `planDay`, `estimateTravelTime`, `recommendTransportTicket`, `getWeather`, `findEvents`
- [x] Tool executor mapping tools → Google Maps / mock weather & events
- [x] Structured tool result types

## Slice 7 — Streaming chat API
- [x] `POST /api/chat` — OpenAI Responses API, streaming, tool loop
- [ ] Persist conversation snippets to Supabase (optional thread id)
- [x] Error handling + rate-limit friendly responses

## Slice 8 — Chat experience
- [x] Chat interface with streaming messages
- [x] User/AI message components, tool-result cards inline
- [x] Route card, attraction card, restaurant card, ticket card
- [x] Map panel sync from tool results (destination, route)
- [x] Optimistic send + skeleton loaders

## Slice 9 — Trip planner & discovery flows
- [x] Dedicated trip view / split layout (chat + map on desktop)
- [x] Nearby discovery rendering from tool results
- [x] Proactive follow-up suggestion chips after AI responses

## Slice 10 — Polish & demo readiness
- [x] Accessibility pass (focus, aria, keyboard)
- [x] Mobile responsive QA
- [x] README with setup instructions for hackathon demo
- [x] Final lint/typecheck pass

---

## Out of scope (post-MVP)

- Native mobile apps
- Real-time transit API integrations (OV-chipkaart live data)
- Multi-city switching UI
- Payment / booking flows
