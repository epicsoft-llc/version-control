# Changelog

All notable changes to this project are documented here, grouped as in
[Keep a Changelog](https://keepachangelog.com/en/1.1.0/). A release is headed by its tag and date,
`## [1.2.3] - YYYY-MM-DD`; changes from before the first tag are headed by their date alone.

## [0.10.12] - 2027-01-01

### Changed
- MapStruct 1.7.0

### Security
- Both images are rebuilt on the current Alpine packages; the published ones lacked musl 1.2.6-r5
  (OVE-20261229-0001 and the rest of the fix for CVE-2026-107891)

## [0.10.11] - 2026-12-25

### Changed
- Spring Boot 4.2.1, springdoc-openapi 3.3.1, Angular 22.3.4, ngx-translate 18.2.0

### Security
- Both images are rebuilt on the current Alpine packages; the published ones lacked BusyBox 1.37.0-r35
  (CVE-2026-38754, CVE-2026-38753, CVE-2025-60876, CVE-2026-124747, CVE-2026-38755) and apk-tools 3.0.15

## [0.10.10] - 2026-12-13

### Changed
- Gradle wrapper 9.9.4, semver4j 6.2.0, springdoc-openapi 3.3.0, Angular 22.3.3, jsdom 31.3.0

### Security
- Both images are rebuilt on the current Alpine packages; the published ones lacked OpenSSL 3.5.10, BusyBox
  1.37.0-r32, apk-tools 3.0.12, libffi 3.8.3 and xz 5.8.5

## [0.10.9] - 2026-11-30

### Fixed
- A Docker Hub image whose newest tags are builds - GitLab Runner pushes one per commit - kept its releases behind
  the five hundred tags a check reads, and the check reported "No candidate matches the rule". A tag pattern
  with a literal start (`^alpine-v…`) now asks Docker Hub only for tags containing it. A preview whose pattern
  starts differently asks Docker Hub itself instead of reusing the stored tags

## [0.10.8] - 2026-11-30

### Changed
- Both images are rebuilt on the current Alpine packages; the published ones lacked libexpat 2.11.0, libffi
  3.8.2, libxml2 2.13.9-r5 and zstd 1.6.0-r1
- Gradle wrapper 9.9.3, semver4j 6.1.0, Vitest 5.1.2

## [0.10.7] - 2026-11-22

### Added
- A history entry can be corrected: `PATCH /api/v1/version-changes/{id}` (JSON merge patch) changes its note, backup,
  rollback path, downtime and issues. Versions, environment and time stay as recorded and are refused in a patch —
  a wrong version is still undone by a new change. `correctedAt` tells when an entry was last corrected, and the
  history on the component page marks it

### Changed
- Spring Boot 4.2.0, springdoc-openapi 3.2.1, Gradle wrapper 9.9.2

## [0.10.6] - 2026-11-19

### Changed
- Angular 22.3.0, vitest 5.1.1

### Security
- The dashboard image carries nginx 1.31.9, which fixes three issues rated major by nginx: CVE-2026-123007 (memory
  corruption in HTTP/2 flow control), CVE-2026-118899 (infinite loop while reading a request body over TLS 1.3) and
  CVE-2026-113425 (use-after-free in the mail proxy module), and further ones rated medium or minor
- Both images carry OpenSSL 3.5.9-r1 with the security patches Alpine added on 2026-11-18

## [0.10.5] - 2026-11-17

### Changed
- jsdom 31.0.1

### Fixed
- A component made of packages, such as Docker from its APT repository, is listed under *Update open* again and gets
  its next target: the check kept at most 200 versions of the whole index, which lists other packages first, so the
  leading package could be cut off entirely, and the proposal then measured the running version against the versions
  of other packages. A check now keeps the newest versions of each configured package, the leading one first, and the
  proposal, the start page and the rule preview look at the leading package under the configured rule, as the check
  itself does. Until the next check, an environment that is behind is offered the version the check reported

## [0.10.4] - 2026-11-13

### Changed
- Angular CLI and Angular build 22.2.7

### Fixed
- A component whose check is switched off no longer stays under *Update check failed* on the start page and in the
  daily notification: no scheduled check ran again, so its last failure stood there for good. A check asked for by hand
  still runs and shows its result on the component page
- A request that fails validation no longer logs an error about a missing message key such as
  `jakarta.validation.constraints.NotNull.message`. The validator asks for these keys with a text of its own to fall
  back on, the translation that comes with Hibernate Validator, and the answer carries that text as before
- A new build of the release that runs — Zammad's `7.2.2-0047` after `7.2.2-0045` — is proposed and listed as an
  update: a suffix of digits alone counts as the build of its release and is compared as a number. Before, the check
  named it as the newest version but nothing proposed it, and a version of two segments such as `17.2-45` lost its
  build the same way

## [0.10.3] - 2026-11-12

### Changed
- *Check now* and *Search links* on the component page ask right away — update check, end-of-life lookup and link
  search alike — instead of refusing inside `vc.check.min-interval` or the weekly end-of-life cycle; the next
  scheduled run counts from them. `vc.check.min-interval` still spaces the scheduled checks and the rule preview
- Angular, Angular CLI and Angular build 22.2.6, Bootstrap 5.3.9, Gradle wrapper 9.9.1; the dashboard tests run on
  jsdom `31.0.0`

## [0.10.2] - 2026-11-03

### Security
- Both images are built with libexpat `2.10.0`, the Alpine security update of 2026-11-02 for CVE-2026-113351,
  CVE-2026-115506, CVE-2026-117610 and CVE-2026-118370

### Changed
- The dependency check uses `one.epicsoft.depcheck` `0.6.1` from the Gradle Plugin Portal, without another repository;
  the dashboard tests run on vitest `5.1.0`

### Fixed
- The dashboard lockfile resolves every package from the public npm registry again; the dashboard image could not be
  built from it

## [0.10.1] - 2026-11-02

### Fixed
- A Docker Hub repository whose tags fill their last page exactly — 200 tags at 100 a page — no longer fails its
  check with 404: the check follows Docker Hub's `next` link and stops where it ends instead of asking for one page
  more

## [0.10.0] - 2026-11-01

### Added
- The component page shows under *Source and rule* where a component lives — repositories, images, website, upgrade
  guide, support policy and end-of-life page —, each with the site's icon and opening in a new tab. Derived from the
  source and the end-of-life product, and found by a link search of its own: the package URLs of the product on
  endoflife.date, the repositories an image's description on Docker Hub links to, and the website of every GitHub
  repository found. Weekly per component (`vc.links.check-interval`), right after its source changes, and on *Search
  links*; a site that does not answer keeps what it found before
- Links of one's own per component in the master data, for what the search does not find
- `GET` and `POST /api/v1/link-searches` read every link of a component and search them now; a component takes the
  links kept by hand as `links`
- Copy buttons behind the component names in the task list, the matrix, on the component page and in the master
  data, and behind the source and the package names

## [0.9.1] - 2026-11-01

### Fixed
- A tag with a variant in front of the version, such as `alpine-v19.5.2` or `rest-api-1.6.16`, counts as pinned
  instead of moving, and a component without a tag rule of its own gets one derived from it, the variant kept
- A tag that names a channel behind the version, such as `2.4.0-latest`, counts as moving — it follows every
  release of that line

### Changed
- Angular 22.2.4, Angular CLI and Angular build 22.2.5, tslib 2.9.1; Gradle plugin `one.epicsoft.depcheck` 0.6.0

## [0.9.0] - 2026-10-28

### Added
- A known vulnerability can be ignored per component, with the reason required: it is no task any more, leaves the
  daily notification and the matrix, and the component page keeps it folded under *Ignored* with its reason and
  *Show again*. Lookups do not bring it back; a new CVE of the component still shows up
- `PUT` and `DELETE /api/v1/vulnerabilities/ignores` ignore a CVE and take it back; the report lists the ignored ones
  under `ignored`

### Changed
- The backend needs about a fifth less memory: the image starts the JVM with the serial collector, the C1 compiler
  only and compact object headers (`JAVA_MEMORY`, empty for the JVM's defaults), measured 277 instead of 341 MiB.
  It keeps at most four database connections instead of ten, which saves PostgreSQL a process each

### Security
- The dashboard is built with ngx-translate 18.1.0, whose HTTP loader encodes the language in the request URL and
  refuses dot segments — the dashboard only loads the languages it ships and was not affected

## [0.8.0] - 2026-10-27

### Added
- Known vulnerabilities, optional: with a Dependency-Check database on H2, MariaDB, MySQL or PostgreSQL
  (`VC_VULNERABILITIES_DB_URL`, `_USERNAME`, `_PASSWORD`, and `_DRIVER` for the JAR of its JDBC driver, mounted from
  outside — only PostgreSQL's is built in), a component that names its CPE vendor and product is looked up once a
  day and after every new version. The component page lists the CVEs per environment, the matrix marks the cell,
  and a CVE that is exploited or reaches `vc.vulnerabilities.task-min-score` (9.0) is a task and goes into the daily
  notification.
  Setting it up, with ready-made databases from https://nvd.epicsoft.one/: `docs/vulnerabilities.md`
- `GET` and `POST /api/v1/vulnerabilities` read and run the lookup; `GET /api/v1/settings` says whether a database
  is configured

## [0.7.0] - 2026-10-27

### Changed
- Debian package versions are written short, `29.9.2-1` instead of `5:29.9.2-1~ubuntu.24.04~noble`, on every page and
  in the daily notification. Hovering shows the version as it was recorded; copy buttons, inputs and the API keep it
  complete. Image tags, release tags and digests are written as before

### Added
- `VC_DISPLAY_DEBIAN_VERSIONS=full` writes Debian package versions in full again; `GET /api/v1/settings` tells a client
  which form the installation uses

## [0.6.3] - 2026-10-26

### Fixed
- The matrix no longer marks a Debian package as deviating when only the distribution it was built for differs:
  `5:29.9.2-1~ubuntu.24.04~noble` and `5:29.9.2-1~ubuntu.26.04~resolute` are the same version. Another upstream
  version or package revision is still marked

## [0.6.2] - 2026-10-26

### Fixed
- Clearing the end-of-life product of a component, or changing its product or cycle, drops the end of support
  looked up before. A cleared product left the old date on the task list and in the daily notification for good;
  the leftovers are removed on start

## [0.6.1] - 2026-10-25

### Changed
- A component that updates itself shows no versions: the matrix marks its environments with the circular arrow
  instead of the version recorded last, without a deviation, and its page leaves out the proposal and the buttons
  to change a version or plan a rollout. The history stays

## [0.6.0] - 2026-10-25

### Added
- The decision `AUTO_UPDATE` for a component that updates itself — an updater on the host installs every new
  version, so none of them is a task. Like `HELD` it needs no newer version to be decided again, but it asks for
  no reason; the matrix and the component page mark it with a circular arrow

## [0.5.2] - 2026-10-25

### Fixed
- The translations and the icon are asked for again on every load: they keep their names from release to
  release, and a browser that had cached an older file showed a newly added key as the key itself — the icon
  was even marked as unchanging for a year

## [0.5.1] - 2026-10-25

### Fixed
- Dates follow the language of the interface: the German page wrote them in English, "Oct 24, 2026" instead of
  "24.10.2026", because Angular's date pipe formats in the language fixed when the application starts

## [0.5.0] - 2026-10-25

### Added
- Dependency `@fontsource-variable/inter` 5.3.0 — the typeface comes with the dashboard, no font service is
  called

### Changed
- A new look: other colours, Inter as the typeface and calmer shapes — a dark header, every section of a page
  on a card of its own, buttons as pills, the versions in the matrix as chips. A long list of versions on the
  way to the target stays folded until it is opened
- The translations are maintained in the repository: the JSON files are the source, written by hand like
  code, and no build fetches them any more. `./gradlew :core:check` and `npm run i18n:verify` make sure every
  language carries every key with a text and the same placeholders, one key per line in alphabetical order,
  and that no key is left over which the code no longer uses

### Removed
- The Gradle plugin `one.epicsoft.tolgee`, the pull script of the dashboard and the variables `VC_TOLGEE_URL`,
  `VC_TOLGEE_PROJECT_ID` and `VC_TOLGEE_API_KEY`

### Fixed
- The versions on the way to the target wrap instead of pushing the component page sideways
- The API description no longer looks its texts up as message keys: since 0.3.0 every request of
  `/api/v1/openapi.json` wrote a few hundred error lines into the log, and every start a warning that the
  endpoint is on

## [0.4.0] - 2026-10-25

### Added
- A component can be held on its version for good: the decision `HELD` needs a reason, no newer version reopens it, and
  the matrix and the component page show it with a lock and the reason. The decision dialog is on the component page as
  well now, for components that are not on the task list
- Rollout plans per environment — version, day and note, planned from the component page or through
  `PUT /api/v1/component-environments/{id}/plan`. A plan ends by itself once its version, or a newer one, is recorded.
  Until then the task list shows it last, under "Rollout planned"; once the day has passed it moves up to "Rollout
  overdue", which the daily notification reports
- The upgrade proposal lists every version between the running one and the target, oldest first, each linked to its
  release notes: by itself for GitHub releases, otherwise through the new component field `releaseNotesUrl`, in which
  `{version}` stands for the tag
- A change log per component: every changed field of its master data, every decision and every rollout plan, with the
  value before and after (`GET /api/v1/components/{id}/changes`). The component page shows it, and the end of the task
  list shows the latest changes of the project (`GET /api/v1/component-changes`)
- Migration `V0.4.0` with the columns of the rollout plan, the release notes URL and the table `component_change`

### Changed
- Spring Boot 4.1.2; Angular CLI and Angular build 22.2.4

## [0.3.0] - 2026-10-25

### Added
- The API describes itself: an OpenAPI 3.1 document at `/api/v1/openapi.json`, with a summary for every operation,
  the meaning of every enum value — what `SKIPPED` or `POSTPONED` do to the task list, what `checkEnabled` stops —
  and the error shape every operation shares. Without the Swagger UI
- `PATCH /api/v1/components/{id}` changes single fields of a component as a JSON merge patch (RFC 7386): a field that
  is left out keeps its value, `null` clears it, a list replaces the stored one. A field the component does not have is
  refused rather than ignored
- Dependency `springdoc-openapi-starter-webmvc-api` 3.2.0 for the API description

### Fixed
- The packages of a component are validated without the Hibernate Validator warning about `@Valid` on a list

## [0.2.2] - 2026-10-20

### Security
- The dashboard is built with Angular 22.2.3, which fixes a denial of service in the router's server-side rendering —
  the dashboard renders in the browser only and was not affected

## [0.2.1] - 2026-10-20

### Security
- Both images upgrade the Alpine packages of their base image when they are built, so a release carries the fixes
  published until then — 0.2.0 still shipped OpenSSL 3.5.8, expat 2.8.5 and an older zlib

## [0.2.0] - 2026-10-16

### Added
- A copy button behind every version number — matrix, task list, component page — puts exactly that version on the
  clipboard, without the whitespace that selecting it by hand picks up

## [0.1.2] - 2026-10-16

### Fixed
- A changed version rule — pattern, major line, prereleases, strategy — applies to the last check right away, from
  the versions it found, instead of at the next check up to two days later. Until then a component held on major 17
  was still offered 18 in the matrix

## [0.1.1] - 2026-10-16

### Fixed
- The matrix, the task list and the master data keep the project you chose — after a reload and on the way back
  from a component page, instead of starting on the first project again. A component page switches to its own
  project, so a link straight to it leads back into the right matrix

## [0.1.0] - 2026-10-16

### Added
- Mail as a channel for the daily notification, through any SMTP server — `VC_MAIL_HOST`, `_PORT`, `_SECURITY`
  (`starttls`, required rather than attempted, `tls` or `none`), `_USERNAME`, `_PASSWORD`, `_FROM` and `_TO` (comma
  separated). Off until host, sender and recipient are set
- `NotificationChannel` as the interface of all channels; a new channel is one implementation and a constant in
  `ChannelType`
- `deploy/compose.yml` and `.env.example` pass the `VC_MAIL_*` settings to the backend
- Dependency `spring-boot-starter-mail` for the SMTP channel
- This changelog; `CONTRIBUTING.md` asks for a line per change a user notices
- Releases are published to Docker Hub as `epicsoft/version-control` and get a GitHub release with the notes
  from this changelog. A release `1.2.3` is tagged `vc-core-1.2.3` and `vc-dashboard-1.2.3` and moves `-1.2`,
  `-1` and `-latest` along, in both registries
- `VC_IMAGE_REPOSITORY` chooses the registry the compose file pulls from

### Changed
- The daily notification goes to every configured channel and counts as reported only once all of them delivered
  it: a failing channel repeats the news on the others the next day instead of losing it for its own readers
- Gradle wrapper 9.8.1
- The README reads the same on GitLab, GitHub and Docker Hub: absolute links and images, where the images are,
  where to report issues and what the MIT license covers

### Fixed
- The first check of a component with packages (APT repository) ended in a server error instead of storing its
  result, so such a component never got a successful check

## 2026-09-03

### Added
- Inventory of the versions each component runs in each environment, with a version matrix that marks environments
  which disagree and tells a deliberately empty cell from one nobody has filled in
- Task list as the start page: out of support, update available, blocked, failing checks — in a fixed order
- Update checks against Docker Hub, GitHub releases and APT repositories, spread across the day; manual components
  without a source are a regular case, never an error
- Version rules per component, the largest allowed step (`maxStep`), upgrade stops and an upgrade path through
  intermediate versions
- End-of-life tracking from endoflife.date with warning and escalation thresholds
- Dependencies between components, evaluated per environment, with blocked updates naming the constraint
- History of every version change with note, backup reference, rollback path and downtime, and decisions that
  postpone an update until a follow-up date
- Daily Telegram summary of what is new; nothing is sent on a day without news
- Interface in English and German
- Images `vc-core` and `vc-dashboard` in the GitLab Container Registry, PostgreSQL schema through Flyway, and
  `deploy/compose.yml` to run all three
