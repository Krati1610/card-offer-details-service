/**
 * Copyright (c) [Year] [Your Company/Name]
 *
 * This software is licensed under the [Your License Type].
 * 
 */
package com.barclays.offers.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

import com.barclays.offers.builder.OffersResponseBuilder;
import com.barclays.offers.exception.BusinessException;
import com.barclays.offers.exception.OffersInvalidRequestDataException;
import com.barclays.offers.exception.SystemException;
import com.barclays.offers.model.OffersResponse;
import com.barclays.offers.util.OfferDetailsConstant;

/**
 * Global exception handler for offer-related errors.
 */
@ControllerAdvice
public class OfferDetailsControllerAdvice {

	@Autowired
	OffersResponseBuilder offersResp;

	@ExceptionHandler(value = OffersInvalidRequestDataException.class)
	@ResponseBody
	public OffersResponse handleInvalidRequestException(OffersInvalidRequestDataException exception) {
		return offersResp.buildOffersResp(exception.getRespCode(), exception.getRespMsg());
	}

	@ExceptionHandler(value = BusinessException.class)
	@ResponseBody
	public OffersResponse handleBusinessException(BusinessException exception) {
		// Return a response using the response code and message from the exception
		return offersResp.buildOffersResp(exception.getRespCode(), exception.getRespMsg());
	}

	@ExceptionHandler(value = SystemException.class)
	@ResponseBody
	public OffersResponse handleSystemException(SystemException exception) {
		return offersResp.buildOffersResp(exception.getRespCode(), exception.getRespMsg());
	}

	@ExceptionHandler(value = Exception.class)
	@ResponseBody
	public OffersResponse handleGenericException(Exception exception) {
		return offersResp.buildOffersResp(OfferDetailsConstant.GENERIC_ERROR_CODE,
				OfferDetailsConstant.GENERIC_ERROR_MSG);
	}

	/**
	 * Creates a standardized OffersResponse based on provided response code and
	 * message.
	 *
	 * @param respCode the response code
	 * @param respMsg  the response message
	 * @return the constructed OffersResponse
	 */

}
