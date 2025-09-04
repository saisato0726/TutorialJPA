package com.techacademy;

import org.springframework.data.jpa.repository.JpaRepository;

//リポジトリは JpaRepository インタフェースを継承したインタフェースとして用意します
public interface CountryRepository extends JpaRepository<Country, String>{
	
}