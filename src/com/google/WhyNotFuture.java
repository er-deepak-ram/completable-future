package com.google;

import java.time.LocalTime;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
//												Demo to demonstrate that Future cannot be manually completed
public class WhyNotFuture {

	public static void main(String[] args) throws InterruptedException, ExecutionException {
		
		ExecutorService service = Executors.newFixedThreadPool(10);
		// submit() takes argument of type Callable
		Future<List<Integer>> future = service.submit(() -> {
			// Assume you are doing API call
			System.out.println("Thread: " + Thread.currentThread().getName() + " making API call at " + LocalTime.now());
			delay(1);	// main thread will be blocked for 1 min
			return Arrays.asList(1, 2, 3, 4, 5);
		});
		
		List<Integer> list = future.get();
		System.out.println("Response got from API: " + list + " Current Thread " + Thread.currentThread().getName() + "At: " + LocalTime.now());
	}
	
	private static void delay(int min) {
		try {
			TimeUnit.MINUTES.sleep(min);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

}
