<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<h3>Valid User Data</h3>
<%  
String name=request.getParameter("name");
int age =  Integer.parseInt(request.getParameter("age"));
String country = request.getParameter("country");
String adhar = request.getParameter("adhar");
String gender = request.getParameter("gender");
String str="";
if(gender.equalsIgnoreCase("male"))
{
	if(age>21 && age<60)
	{
		str+="Mr."+name+"Eligible for marraige.Think one more time before taking decision.";
	}
	else
	{
		str+="Mr."+name+"not eligible for marraige.Stay Happy dont be hurry.";
	}
}
else
{
	if(age>18 && age<60)
	{
		str+="Mrs."+name+"Eligible for marraige.Think one more time before taking decision.";
	}
	else
	{
		str+="Mrs."+name+"not eligible for marraige.Stay Happy dont be hurry.";
	}
}

%>
<h3>Name =<%=name %></h3>
<h3>Age = <%=age %></h3>
<h3>Country = <%=country %></h3>
<h3>AdharNumber = <%=adhar %></h3>

<h4><%=str %></h4>

</body>
</html>