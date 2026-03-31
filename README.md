# doc-review-app

Sandbox repository for testing automated documentation sync with Claude Code + GitHub Actions.

## Structure

```
├── src/api/SampleApi.java        Fake Java microservice endpoints
├── docs/api-reference.md         Documentation (auto-maintained by Claude)
├── doc-changes-log.json          Append-only log of all doc change events
└── doc-tracker/                  Next.js dashboard (run locally)
```

## How it works

1. Open a PR modifying `src/` files and merge it into `main`
2. The `claude-doc-sync` workflow triggers
3. Claude analyzes the diff and checks `docs/` for coverage
4. If a doc update is needed, Claude opens a PR on a `docs/pr-{n}` branch
5. An entry is appended to `doc-changes-log.json` on `main`
6. The `doc-tracker` dashboard (localhost:3000) shows the pending change
7. Approve or revert from the dashboard

## Running the dashboard locally

```bash
cd doc-tracker
npm install
cp .env.local.example .env.local   # fill in your GitHub PAT
npm run dev
```
