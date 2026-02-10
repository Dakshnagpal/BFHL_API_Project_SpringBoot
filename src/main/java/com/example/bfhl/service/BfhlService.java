/*package com.example.bfhl.service;

public class BfhlService {

}
*/

package com.example.bfhl.service;

import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class BfhlService {

    public List<Integer> fibonacci(int n) {
        List<Integer> fib = new ArrayList<>();
        int a = 0, b = 1;
        for (int i = 0; i < n; i++) {
            fib.add(a);
            int temp = a + b;
            a = b;
            b = temp;
        }
        return fib;
    }

    public List<Integer> filterPrimes(List<Integer> arr) {
        List<Integer> primes = new ArrayList<>();
        for (int num : arr) {
            if (isPrime(num)) {
                primes.add(num);
            }
        }
        return primes;
    }

    private boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    public int lcm(List<Integer> arr) {
        int result = arr.get(0);
        for (int i = 1; i < arr.size(); i++) {
            result = lcm(result, arr.get(i));
        }
        return result;
    }

    private int lcm(int a, int b) {
        return (a / gcd(a, b)) * b;
    }

    public int hcf(List<Integer> arr) {
        int result = arr.get(0);
        for (int i = 1; i < arr.size(); i++) {
            result = gcd(result, arr.get(i));
        }
        return result;
    }

    private int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    // Dummy AI response (replace with real API later)
    public String getAIAnswer(String question) {
        if (question.toLowerCase().contains("capital")) {
            return "Mumbai";
        }
        return "Unknown";
    }
}
