/**
 * Copyright (c) [Year] [Your Company/Name]
 *
 * This software is licensed under the [Your License Type].
 * 
 */
package com.barclays.offers.enrollment.svcclient;


import java.util.Date;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

import com.barclays.offers.model.EnrollmentRequest;
import com.barclays.offers.model.EnrollmentResponse;

/**
 * 
 */
@Component
public class EnrollmentServiceClientImpl implements IEnrollmentServiceClient {

	@Value("${enrollment_dvc_uri}")
	private String enrollmentSvcUri;

	@Autowired
	RestTemplate restTemplate;

	@Override
	public EnrollmentResponse enrollment(EnrollmentRequest enrollmentRequest) {

		EnrollmentResponse response = new EnrollmentResponse();
		
		

		MultiValueMap<String, String> headers = new LinkedMultiValueMap<String, String>();
		
		restTemplate = new RestTemplate();

		headers.add("authToken", " ");
		headers.add("channelId", "app");
		headers.add("clientId", "coms");
		headers.add("correlationId", UUID.randomUUID().toString().substring(0, 16));
		headers.add("msgTs", new Date().toString());

		HttpEntity requestEntity = new HttpEntity<EnrollmentRequest>(enrollmentRequest, headers);
		ResponseEntity<EnrollmentResponse> responseEntity = restTemplate.exchange(enrollmentSvcUri, HttpMethod.POST,
				requestEntity, EnrollmentResponse.class);

		if (responseEntity != null && responseEntity.getStatusCode() != null) {

			if (200 == responseEntity.getStatusCode().value()) {

				response = responseEntity.getBody();

			}

		}

		System.out.println("Enrollement Response of enrollmentResponse" + response);
		return response;

	}

	public static void main(String[] args) {
		EnrollmentServiceClientImpl svc = new EnrollmentServiceClientImpl();

		EnrollmentRequest request = new EnrollmentRequest();

		request.setCardNumber("123456789123456");
		request.setDate("11-12-2021");
		request.setName("Vani");

		EnrollmentResponse enrollment = svc.enrollment(request);

		System.out.println(enrollment);

	}
}
