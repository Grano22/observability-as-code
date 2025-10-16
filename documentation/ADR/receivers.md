# ADR - Chosen receivers to collect CPU metrics

## Table of contents

* [Summary](#summary)
    * [Preamble](#preamble)
    * [Status](#status)
    * [Decision drivers](#decision-drivers)
    * [Prospects](#prospects)
* [Details](#details)
    * [Assumptions](#assumptions)
    * [Constraints](#constraints)
    * [Perspectives](#perspectives)
    * [Arguments](#arguments)
    * [Implications](#implications)
* [Follow-us](#follow-ups)
* [Related](#related)
    * [Related decisions](#related-decisions)
    * [Related requirements](#related-requirements)
    * [Related artifacts](#related-artifacts)
    * [Related principles](#related-principles)
* [Notes](#notes)


## Summary

### Preamble

The user need appeared to have CPU monitoring dashboard with the `cpu_usage` metrics visualized.

### Status

**Draft**

### Decision drivers

Describe most important things that were used to make final decision.

### Prospects

Use only `docker_stats` receiver:
* ✅ Cheap to implement for the docker/docker swarm environment
* ❌ Limited only to the docker/docker swarm environment
* ❌ Limited numbers of available metrics
* ❌ Docker socket must be exposed to the container - security risk
* ❌ Stability of all provided metrics: Development
  * ➡️ Can be used with read only mount inside sidecar
* Available data sources:
  * container_cpu_throttling_time [vector]
  * container_cpu_usage_total [vector]
  * container_cpu_usage_limit
  * container_cpu_usage_kernelmode [vector]
  * container_cpu_throttling_periods
  * container_cpu_periodss

Use `hostmetrics` and `ebpf`
* ✅ Can be used also inside k8s, vm and in the other places.
* ✅ Provides huge number of data sources = more interesting metrics
* ❌ We need to expose host details to the container
* ❌ Requires additional capabilities and even access to the host fs
* Available data sources:
  * system.cpu.utilization
  * system.cpu.time

## Details

### Assumptions

* Available metrics:
    * container_cpu_throttling_severity
    * container_allocated_cpu_saturation_percent
    * container_syscall_ratio
    * container_throttling_period_density

### Constraints

### Perspectives

### Arguments

### Implications

## Follow-ups

No follow-ups

## Related

### Related decisions

### Related requirements

### Related artifacts

### Related principles

## Notes

