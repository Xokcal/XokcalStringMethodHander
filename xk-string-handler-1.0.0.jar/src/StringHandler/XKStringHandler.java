package StringHandler;

//xk-string-handler-1.0.0.jar
//xk-string-handler-1.0.1.jar
public interface XKStringHandler {
    public String[] separateWordMeaning(String targetWordMeaningString);
    public boolean handleMeaningMatch(String[] wordCollection, String inputMeaning);
    public String removeContinuousRepeation(String string);
    public String remainUniqueString(String string);
    public String reverseMainMethod(String string);
    public String fullWritingFormOfChineseStandardCapitalAmountNumerals(String number);
    public String AbbreviatedWritingFormOfChineseStandardCapitalAmountNumerals(String number);
    public String substring(String originString, String substringTargetString);
    public String substringIgnoreSpace(String originString, String substringTargetString , int substringLength);
    public String substring(String originString, int substringStart);
    public String substring(String originString , int substringStart , int substringEnd);
    public String substring(String originString, String substringTargetString , int substringLength);
    public String removeSpace(String string);
}
