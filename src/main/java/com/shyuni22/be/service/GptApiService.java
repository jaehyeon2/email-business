package com.shyuni22.be.service;

import com.shyuni22.be.beans.model.GptResponseModel;
import com.shyuni22.be.beans.param.CompanyParam;

public interface GptApiService {
	public GptResponseModel getGPTResponse(CompanyParam companyParam) throws Exception;
}
