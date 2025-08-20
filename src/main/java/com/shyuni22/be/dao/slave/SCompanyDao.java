package com.shyuni22.be.dao.slave;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Repository;

import com.shyuni22.be.beans.model.CompanyModel;

@Repository
public interface SCompanyDao {

	public CompanyModel sltCompany(Map<String, Object> map) throws SQLException;
	public List<CompanyModel> sltCompanyList(Map<String, Object> map) throws SQLException;
	public int sltCompanyCount(Map<String, Object> map) throws SQLException;
	
}