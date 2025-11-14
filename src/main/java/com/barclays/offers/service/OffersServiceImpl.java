/**
 * Copyright (c) [Year] [Your Company/Name]
 *
 * This software is licensed under the [Your License Type].
 * 
 */
package com.barclays.offers.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.barclays.offers.builder.OffersRequestBuilder;
import com.barclays.offers.builder.OffersResponseBuilder;
import com.barclays.offers.dao.IOfferDao;
import com.barclays.offers.enrollment.svcclient.IEnrollmentServiceClient;
import com.barclays.offers.exception.BusinessException;
import com.barclays.offers.exception.SystemException;
import com.barclays.offers.model.CardVerifyRequest;
import com.barclays.offers.model.CardVerifyResponse;
import com.barclays.offers.model.EnrollmentRequest;
import com.barclays.offers.model.EnrollmentResponse;
import com.barclays.offers.model.OffersDaoRequest;
import com.barclays.offers.model.OffersDaoResponse;
import com.barclays.offers.model.OffersRequest;
import com.barclays.offers.model.OffersResponse;
import com.barclays.offers.verify.svcclient.ICardVerifyServiceClient;

/**
 * 
 */
@Component
public class OffersServiceImpl implements IOffersService {

	@Autowired
	IEnrollmentServiceClient enrollmentServiceClient;
	@Autowired
	ICardVerifyServiceClient cardverifySvcClient;
	@Autowired
	IOfferDao offersDao;
	@Autowired
	OffersRequestBuilder requestBuilder;
	@Autowired
	OffersResponseBuilder responseBuilder;

	@Override
	public OffersResponse getOffers(OffersRequest offersRequest) throws BusinessException, SystemException {
		// 1. get the request from controller layer

		// 2. prepare the request for card verify i .e convert offer request to
		// cardverify request

		CardVerifyRequest cardVerifyReq = requestBuilder.buildCardverifyReq(offersRequest);

		// 3. call cardVerify service client by sending cardverify request and get the
		// card verify response

		CardVerifyResponse cardVerifyResp = cardverifySvcClient.verifyCard(cardVerifyReq);

		// 4. prepare the request for enrollment service client
		EnrollmentRequest enrollmentRequest = requestBuilder.buildEnrollmentRequest(offersRequest);

		// 5. call enrollment service client and get the response

		EnrollmentResponse enrollmentResp = enrollmentServiceClient.enrollment(enrollmentRequest);

		// 6.apply the business logic on enrollmentResp

		// 7. call dao and get the response.
		OffersDaoRequest daoReq = requestBuilder.builDaoRequest(offersRequest);

		// 8. call dao by sending offersDoRequest and get the response
		OffersDaoResponse daoResp = offersDao.getOffer(daoReq);

		// 9 . apply business logic in dao response

		// 10. preapre the offer response
		OffersResponse offersResp = responseBuilder.buildOffersResp(daoResp, cardVerifyResp, enrollmentResp);

		return offersResp;
	}

}
