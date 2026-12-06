import http from 'k6/http';
import { check, sleep } from 'k6';

export const options = {
    stages: [
        { duration: '10s', target: 5 },
        { duration: '10s', target: 50 },
        { duration: '30s', target: 50 },
        { duration: '10s', target: 5 },
        { duration: '20s', target: 5 },
        { duration: '10s', target: 0 },
    ],

    thresholds: {
        http_req_failed: ['rate<0.05'],
        http_req_duration: ['p(95)<3000'],
        checks: ['rate>0.95'],
    },
};

export default function () {
    const response = http.get('https://quickpizza.grafana.com');

    check(response, {
        'Status is 200': (r) => r.status === 200,
        'Response body is not empty': (r) => r.body && r.body.length > 0,
    });

    sleep(1);
}
