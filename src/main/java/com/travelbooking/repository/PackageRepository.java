package com.travelbooking.repository;

import java.util.List;

import org.hibernate.criterion.Restrictions;
import org.springframework.stereotype.Repository;
import com.travelbooking.entity.Packages;


@Repository
public class PackageRepository extends RepositoryBase {

 

	public Boolean addPackage(Packages pkg) {
		getSession().save(pkg);
		return true;
	}

	public List<Packages> getPackages() {
		
		return getSession().createCriteria(Packages.class).list();
	}

	public Packages getPackageById(Integer packageId) {
		return (Packages) getSession().createCriteria(Packages.class).add(Restrictions.eq("packageId" , packageId)).list().get(0);
	}

	public Boolean updatePackageById(Packages pkg, Integer packageId) {
		Packages oldPkg = getSession().get(Packages.class, packageId);
        if (oldPkg == null) return false;

        if (pkg.getPackageName() != null)
            oldPkg.setPackageName(pkg.getPackageName());

        if (pkg.getDestination() != null)
            oldPkg.setDestination(pkg.getDestination());

        if (pkg.getDrationDays() != null)
            oldPkg.setDrationDays(pkg.getDrationDays());

        if (pkg.getPrice() != null)
            oldPkg.setPrice(pkg.getPrice());

        if (pkg.getDescription() != null)
            oldPkg.setDescription(pkg.getDescription());

        if (pkg.getIsActive() != null)
            oldPkg.setIsActive(pkg.getIsActive());
        return true;
	}

	public boolean deletePackage(Integer packageId) {
		Packages pkg = getSession().get(Packages.class, packageId);
		if(pkg == null) return false;
		getSession().remove(pkg);
		return true;
	}

}
