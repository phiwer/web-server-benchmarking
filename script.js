import http from 'k6/http';
import { sleep, check } from 'k6';

export const options = {
  stages: [
    { duration: '5s', target: 20 },
    { duration: '5s', target: 10000 },
    { duration: '5s', target: 10000 },
    { duration: '5s', target: 15000 },
    { duration: '5s', target: 15000 },
    { duration: '5s', target: 20000 },
    { duration: '5s', target: 20000 },
    { duration: '5s', target: 0 },
  ],
};

export default function() {
  let res = http.get('http://localhost:8080/endpoint');
  check(res, { "status is 200": (res) => res.status === 200 });
  sleep(1);
}
