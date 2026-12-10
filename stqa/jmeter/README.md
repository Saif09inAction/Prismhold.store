# JMeter test plan

Create a Thread Group and add three HTTP Request samplers. Set the server name to the approved staging API host, not a production host unless written approval is provided.

| Sampler | Method | Path | Assertions |
|---|---|---|---|
| JM-01 Health | GET | /api/health | Response code 200 |
| JM-02 Products | GET | /api/products | Response code 200; response is valid JSON |
| JM-03 Categories | GET | /api/categories | Response code 200; response is valid JSON |

Suggested demonstration settings for a non-production environment: 5 virtual users, 1-second ramp-up, 2 loop iterations. Begin lower if the environment is small. These are demonstration settings, not a capacity claim.

Add:
- Summary Report
- Aggregate Report
- View Results Tree (debug only; remove for load runs)
- Response Assertion for HTTP 200
- JSON/JMESPath assertion if plugin support is available

Run and save results:
`jmeter -n -t prismhold-api.jmx -l results.jtl -e -o report`

Record throughput, average, p90, error percentage, and test host. Do not claim performance thresholds without an agreed service-level target.