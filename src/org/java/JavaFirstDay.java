package org.java;

import java.sql.Array;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.jar.Attributes.Name;

public class JavaFirstDay {
	public static void main(String[] args) {
	HashMap<String,Integer> city = new HashMap<String,Integer>();
	city.put("imran", 23);
	city.put("amir", 6);
	System.out.println(city.get("i mran"));
	}
}