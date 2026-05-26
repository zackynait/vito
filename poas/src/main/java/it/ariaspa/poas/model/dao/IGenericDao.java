package it.ariaspa.poas.model.dao;

public interface IGenericDao {
	public String getMessageByKey(String key);
	public String getMessageByKey(String key, String[] args);
}