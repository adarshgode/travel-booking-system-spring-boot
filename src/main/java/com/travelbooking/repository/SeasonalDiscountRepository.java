package com.travelbooking.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.travelbooking.entity.SeasonalDiscount;

@Repository
public class SeasonalDiscountRepository extends RepositoryBase{

	public Boolean addDiscount(SeasonalDiscount discount) {
		getSession().save(discount);
		return true;
	}

	public List<SeasonalDiscount> getActiveDiscounts(LocalDate today) {
		String hql = "FROM SeasonalDiscount d " +
	             "WHERE :today BETWEEN d.startDate AND d.endDate";

		return getSession()
	        .createQuery(hql, SeasonalDiscount.class)
	        .setParameter("today", today)
	        .getResultList();
	}
	
}
