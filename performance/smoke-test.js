
import http from 'k6/http';
import { check, sleep } from 'k6';

export const options = {
    vus: 1,
    iterations: 5,

    thresholds: {
        http_req_failed: ['rate<0.01'],
        http_req_duration: ['p(95)<2000'],
    },
};

export default function () {
    const response = http.get('https://quickpizza.grafana.com');

    check(response, {
        'Status is 200': (r) => r.status === 200,
        'Response body is not empty': (r) => r.body.length > 0,
    });

    sleep(1);
}
