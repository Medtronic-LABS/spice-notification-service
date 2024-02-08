package com.mdtlabs.coreplatform.notificationservice.service;

import java.util.List;

import com.mdtlabs.coreplatform.commonservice.common.model.dto.SmsDTO;
import com.mdtlabs.coreplatform.commonservice.common.model.entity.OutBoundSMS;

/**
 * <p>
 * This an interface class for SMS service you can implemented this class in any
 * class.
 * </p>
 *
 * @author Jeyaharini T A
 */
public interface SmsService {

	/**
	 * To send SMS to the phone number.
	 *
	 * @param smsDataList - list of sms dto
	 * @return boolean - true or false on save sms
	 */
	boolean saveOutBoundSms(List<SmsDTO> smsDataList);

	/**
	 * To get all yet to process SMS.
	 *
	 * @return list of OutBoundSMS
	 */
	public List<OutBoundSMS> getOutBoundSms();

	public List<OutBoundSMS> updateOutBoundSms(List<OutBoundSMS> outBoundSms);

}
