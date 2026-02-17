package com.spring.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@Entity
@Table(name = "employer_table")
public class Employer {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "player_seq")
	@SequenceGenerator(sequenceName = "player_seq", name = "PLAYER_SEQ", initialValue = 1, allocationSize = 1)
	private int id;

	@Column(name = "employer_name")
	private String name;

	@Column(name = "employer_age")
	private int age;

	@Column(name = "employer_kids_num")
	private int kidsNumber;

}
