# Demo - CPU usage dashboard in the Grafana

## ℹ️ Overview

![Dashboard preview](./documentation/cpu_usage_dashboard_overview.jpg)

## 📚 Used technologies
* Docker (tested on docker 28.3.3, docker compose plugin v2.18.1)
* Grafana
* Prometheus
* OTEL Collector Contrib + docker_state (dockerstatsreceiver) receiver
* Java 25 + Spring boot 3.5.6 + mvn 4.0.0-rc-4 (Demo app)

__Tested on WSL Ubuntu Distro__

## How to run the project?

Using taskfile.yml:

```shell
task start-dev
```

Using shell:

```shell
source .env.dev

DOCKER_GID=$(getent group docker | cut -d: -f3)
export DOCKER_GID

docker compose up -d
```

## How to stop the project?

Using taskfile.yml:

```shell
task stop-dev
```

Using shell:

```shell
source .env.dev

DOCKER_GID=$(getent group docker | cut -d: -f3)
export DOCKER_GID

docker compose down -v --remove-orphans
```

## ❗ Disclaimer ❗

This repo is based on [https://github.com/grafana/demo-prometheus-and-grafana-alerts](https://github.com/grafana/demo-prometheus-and-grafana-alerts) where author **Pepe Cano** has written original demo. I asked author for permission to use his awesome work as a base for this repo purposes and he agreed.

---

Used documentation

* [OTEL Collector - Filter processor](https://github.com/open-telemetry/opentelemetry-collector-contrib/tree/28faa0317dcffd03f5267e245f2f30436176eddf/processor/filterprocessor)
* [OTEL Collector - Transform processor](https://github.com/open-telemetry/opentelemetry-collector-contrib/tree/28faa0317dcffd03f5267e245f2f30436176eddf/processor/transformprocessor)
* [OTEL Collector - docker_stats](https://github.com/open-telemetry/opentelemetry-collector-contrib/blob/main/receiver/dockerstatsreceiver/documentation.md)

**Remember** - use **name** in the metric context, **metric.name** in the datapoint context