/**
 * Copyright (c) [Year] [Your Company/Name]
 *
 * This software is licensed under the [Your License Type].
 * 
 */
package com.barclays.offers.builder;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import com.barclays.offers.model.CardVerifyResponse;
import com.barclays.offers.model.EnrollmentResponse;
import com.barclays.offers.model.OfferDetails;
import com.barclays.offers.model.OfferDetailsDao;
import com.barclays.offers.model.OffersDaoResponse;
import com.barclays.offers.model.OffersResponse;
import com.barclays.offers.model.StatusBlock;

/**
 * 
 */
@Component
public class OffersResponseBuilder {

	/**
	 * @param daoResp
	 * @param cardVerifyResp
	 * @param enrollmentResp
	 * @return
	 */
	public OffersResponse buildOffersResp(OffersDaoResponse daoResp, CardVerifyResponse cardVerifyResp,
			EnrollmentResponse enrollmentResp) {
		OffersResponse offersResponse = new OffersResponse();
		List<OfferDetails> offerList = new ArrayList<OfferDetails>();

		for (OfferDetailsDao offerDaoDtls : daoResp.getOfferDaoList()) {

			OfferDetails offerDetails = new OfferDetails();

			offerDetails.setDate(offerDaoDtls.getDate());
			offerDetails.setDesc(offerDaoDtls.getDesc());
			offerDetails.setName(offerDaoDtls.getName());
			offerDetails.setImageUrl(offerDaoDtls.getImageUrl());
			offerDetails.setOfferId(offerDaoDtls.getStatus());
			offerDetails.setStatus(offerDaoDtls.getStatus());

			offerList.add(offerDetails);

		}

		StatusBlock status = new StatusBlock();
		status.setRespCode("200");
		status.setRespMsg("Success");
		offersResponse.setOffers(offerList);
		offersResponse.setStatus(status);

		return offersResponse;

	}

	public OffersResponse buildOffersResp(String respCode, String respMsg) {
		OffersResponse offerResponse = new OffersResponse();
		StatusBlock statusBlock = new StatusBlock();

		statusBlock.setRespCode(respCode);
		statusBlock.setRespMsg(respMsg);

		offerResponse.setStatus(statusBlock);
		return offerResponse;
	}

}
