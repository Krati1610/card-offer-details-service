/**
 * Copyright (c) [Year] [Your Company/Name]
 *
 * This software is licensed under the [Your License Type].
 * 
 */
package com.barclays.offers.dao;

import java.util.ArrayList;
import java.util.List;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import com.barclays.offers.exception.BusinessException;
import com.barclays.offers.exception.SystemException;
import com.barclays.offers.model.OfferDetailsDao;
import com.barclays.offers.model.OffersDaoRequest;
import com.barclays.offers.model.OffersDaoResponse;

/**
 * 
 */
@Component
public class MOfferDaoImpl implements IOfferDao {

	@Override
	public OffersDaoResponse getOffer(OffersDaoRequest daoRequest) throws BusinessException, SystemException {

		// 1. get the response frome service

		// 2. prepare the request fro the data base

		// 3. call data base get response

		String dbRespCode = "0";
		String dbRespMsg = "sucess";

		OffersDaoResponse offersDaoResponse = new OffersDaoResponse();

		List<OfferDetailsDao> offerDaoList = new ArrayList<OfferDetailsDao>();

		try {
			if ("0".equals(dbRespCode)) {

				OfferDetailsDao daoDetailsDao1 = new OfferDetailsDao();
				daoDetailsDao1.setDate("01-04-24");
				daoDetailsDao1.setDesc("good");
				daoDetailsDao1.setImageUrl("https://s3.amazon.com:8080/apple.png");
				daoDetailsDao1.setName("applefx");
				daoDetailsDao1.setOfferId("12121");
				daoDetailsDao1.setStatus("active");

				OfferDetailsDao daoDetailsDao2 = new OfferDetailsDao();
				daoDetailsDao2.setDate("01-04-24");
				daoDetailsDao2.setDesc("good");
				daoDetailsDao2.setImageUrl("https://s3.amazon.com:8080/apple.png");
				daoDetailsDao2.setName("applefx");
				daoDetailsDao2.setOfferId("12121");
				daoDetailsDao2.setStatus("active");

				OfferDetailsDao daoDetailsDao3 = new OfferDetailsDao();
				daoDetailsDao3.setDate("01-04-24");
				daoDetailsDao3.setDesc("good");
				daoDetailsDao3.setImageUrl("https://s3.amazon.com:8080/apple.png");
				daoDetailsDao3.setName("applefx");
				daoDetailsDao3.setOfferId("12121");
				daoDetailsDao3.setStatus("active");

				OfferDetailsDao daoDetailsDao4 = new OfferDetailsDao();
				daoDetailsDao4.setDate("01-04-24");
				daoDetailsDao4.setDesc("good");
				daoDetailsDao4.setImageUrl("https://s3.amazon.com:8080/apple.png");
				daoDetailsDao4.setName("applefx");
				daoDetailsDao4.setOfferId("12121");
				daoDetailsDao4.setStatus("active");

				offerDaoList.add(daoDetailsDao1);
				offerDaoList.add(daoDetailsDao2);
				offerDaoList.add(daoDetailsDao3);
				offerDaoList.add(daoDetailsDao4);

				System.out.println("Number of offers in the list: " + offerDaoList.size());

				offersDaoResponse.setOfferDaoList(offerDaoList);
				offersDaoResponse.setRespCode(dbRespCode);
				offersDaoResponse.setRespMsg(dbRespMsg);
			} else if ("100".equals(dbRespCode) || "101".equals(dbRespCode) || "102".equals(dbRespCode)) {

				throw new BusinessException(dbRespCode, dbRespMsg);

			} else if ("111".equals(dbRespCode) || "112".equals(dbRespCode) || "113".equals(dbRespCode)) {

				throw new SystemException(dbRespCode, dbRespMsg);
			} else {

				throw new SystemException("9999", "unknow error from database");
			}
		} catch (BusinessException be) {
			throw be;

		} catch (SystemException se) {

			throw se;
		}

		return offersDaoResponse;
	}

}
