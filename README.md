# Gitology

A dashboard to look into the history of your git repositories.

## Setup

- Fork this repo.
- Add your repositories to `content/repositories.edn`.
- Start a repl (in Emacs).
- Evaluate `(dev/start)` in `dev/gitology/dev.clj`.
  - Gitology will now clone down your repositories, analyze the git history, and
    generate static pages with visualizations and stats.
- Open `localhost:5050` in your browser and peruse the beauty of gitology!

## Release

- `clj -X:build` will build the static pages to `target/gitology`.
- Add your [production url](https://github.com/cjohansen/powerpack?tab=readme-ov-file#sitebase-url)
  to `src/gitology/export.clj` like this:
  ```clojure
  (-> tavlen/config
      (assoc :site/base-url "https://example.com")
      export/export!)
  ```
- Deploy your static site however you like.

## Configuration

Gitology uses [Powerpack](https://github.com/cjohansen/powerpack) to generate
static pages and is configured in `src/gitology/core.clj`. See the documentation
for further options.
