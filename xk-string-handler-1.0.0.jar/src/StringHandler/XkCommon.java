package StringHandler;

public class XkCommon implements XKStringHandler {

    /*
     * 这里是通过分号分割字符串，获取分号之间的每个元素的主方法
     * @Param: targetWordMeaningString
     * */
    @Override
    public String[] separateWordMeaning(String targetWordMeaningString) {
        if (targetWordMeaningString == null || targetWordMeaningString.trim().isEmpty()) {
            return new String[0];
        }
        String[] getWordAllSingleMeaning = new String[getWordPunctionQuantity
                (wordStringTransfromCharArr(targetWordMeaningString)) + 1];
        String[] getMeaningAfterSepare = separateMeaningToArrays(targetWordMeaningString, getWordAllSingleMeaning); //finally the String[] have single word!
        return getMeaningAfterSepare;
    }


    //分割后的方法通过输入的释义判断是否匹配（存在）
    @Override
    public boolean handleMeaningMatch(String[] wordMeaningAfterSeparation, String inputMeaning) {
        for (int i = 0; i < wordMeaningAfterSeparation.length; i++) {
            if (wordMeaningAfterSeparation[i].equals(inputMeaning)) {
                return true;
            }
        }
        return false;
    }

    /*
     * 将原本的字符串转化为char数组类型
     * */
    private static char[] wordStringTransfromCharArr(String targetWordMeaningString) {
        char[] getAllMeaningString = new char[targetWordMeaningString.length()];
        for (int i = 0; i < getAllMeaningString.length; i++) {
            getAllMeaningString[i] = targetWordMeaningString.charAt(i);
        }
        return getAllMeaningString;
    }

    /*
     * 通过wordStringTransfromCharArr方法获得字符串的char数组
     * 如何统计分号的总数以便于后续处理接收数组长度的问题
     * */
    private static int getWordPunctionQuantity(char[] createCharCollecteMeaningStringcharAt) {
        int getWordPunctionQuantity = 0;
        for (int i = 0; i < createCharCollecteMeaningStringcharAt.length; i++) {
            if (createCharCollecteMeaningStringcharAt[i] == '；' || createCharCollecteMeaningStringcharAt[i] == ';') {
                getWordPunctionQuantity++;
            }
        }
        return getWordPunctionQuantity;
    }

    //这里是分割字符串的核心算法主方法
    private static String[] separateMeaningToArrays(String targetWordMeaningString, String[] getWordAllSingleMeaning) { //String[] length = wordNumber
        int[] meaningStringIndexCollection = getPunctionAndTweEdgePositionIndex(targetWordMeaningString); //int[]{0 , 3 , 7}
        char[] charCollecteMeaningStringcharAt = wordStringTransfromCharArr(targetWordMeaningString); //char[] to meaningString
        int index = 0; //[0 , 1 , 2] length = 3
        String[] getWordAllSingleMeaningArray = separateByPunctionPosition(getWordAllSingleMeaning,
                meaningStringIndexCollection, charCollecteMeaningStringcharAt, index);
        String[] getFinallyWordAllSingleMeaningArray = removeArraysNullByForeach(getWordAllSingleMeaningArray);
        return getFinallyWordAllSingleMeaningArray;
    }

    /*
     * 通过分号的位置将夹在两个分号中间，或在最两边的的释义提取出来
     * 前面已经用getPunctionAndTweEdgePositionIndex将所有要分开的索引提取了出来
     * */
    private static String[] separateByPunctionPosition(String[] getWordAllSingleMeaning, int[] meaningStringIndexCollection, char[] charCollecteMeaningStringcharAt, int index) {
        for (int i = index; i < meaningStringIndexCollection.length - 1; i++) { //index = 0  [0 , 3 , 7]  meaningStringIndexCollection.length - 1 = {2}
            if (index == 0) {
                for (int j = meaningStringIndexCollection[index];
                     j < meaningStringIndexCollection[index + 1]; j++) { // j = 0 ; j < 3
                    getWordAllSingleMeaning[index] += charCollecteMeaningStringcharAt[j];
                }
            } else {
                for (int j = meaningStringIndexCollection[index] + 1;
                     j < meaningStringIndexCollection[index + 1]; j++) { // j = 0 ; j < 3
                    getWordAllSingleMeaning[index] += charCollecteMeaningStringcharAt[j];
                }
            }
            index++;
        }
        return getWordAllSingleMeaning;
    }


    /*
     * 下面这两个方法separateStringCollctionNull和separateNullCoreMethod是为了处理在方法separateByPunctionPosition
     * 获得的数组在获得最终值时，数组每一个元素都有null，用来去除每个元素前的的null字符的。
     * 此时数组getWordAllSingleMeaning每个元素前面都含有null,通过遍历并在遍历时将每个元素通过方法removeArraysNull去除null字段
     * separateIndex：是去除每个元素前面null的固定长度
     * */
    private static String[] removeArraysNullByForeach(String[] getWordAllSingleMeaning) {
        String[] newGetWordAllSingleMeaning = new String[getWordAllSingleMeaning.length]; //create new arrays
        for (int i = 0; i < getWordAllSingleMeaning.length; i++) {
            newGetWordAllSingleMeaning[i] = removeArraysNull(getWordAllSingleMeaning[i], 3);
        }
        return newGetWordAllSingleMeaning;
    }

    /*
     * 这里是通过固定的索引separateIndex（3）去除每个数组中每个元素开头的null
     * */
    private static String removeArraysNull(String stringBeforeSeparate, int separateIndex) { //null丰富的
        StringBuilder newString = new StringBuilder();
        for (int i = 0; i < stringBeforeSeparate.length(); i++) {
            if (i > separateIndex) {
                newString.append(stringBeforeSeparate.charAt(i));
            }
        }
        return newString.toString();
    }


    /*
     * (targetWordMeaningString)) + 2:这里加2是因为不仅仅是获得分号的索引，还要考虑
     * 两个边界的索引，所以要增加两个空间
     * */
    private static int[] getPunctionAndTweEdgePositionIndex(String targetWordMeaningString) { //verify is success!
        int[] getDotIndex = new int[(getWordPunctionQuantity
                (wordStringTransfromCharArr(targetWordMeaningString)) + 2)];
        getDotIndex[0] = 0;
        int index = 1;
        for (int i = 0; i < targetWordMeaningString.length(); i++) {
            if (targetWordMeaningString.charAt(i) == '；' || targetWordMeaningString.charAt(i) == ';') {
                getDotIndex[index] = i;
                index++;
            }
        }
        getDotIndex[getDotIndex.length - 1] = targetWordMeaningString.length();
        return getDotIndex;
    }


    /*
     * 以下是处理去除重复字符串的两个主方法，分别为：
     * removeContinuousRepeation -> 处理连续重复时只保留一个字符
     * remainUniqueString -> 处理整个字符串所有字符不重复
     * */

    /*
     * 这个是去除连续字符的去除功能主方法
     * */
    @Override
    public String removeContinuousRepeation(String string) {
        if (string == null || string.trim().isEmpty()) {
            return "";
        }
        String[] strings = stringTransformStringArrays(string);
        int[] repeationStringIndex = getRepeationStringIndex(strings);
        int repeationtotal = getRepeationtotal(repeationStringIndex);
        String getRemoveRepeation = removeRepeationStringByIndex(strings, repeationStringIndex, repeationtotal);
        return getRemoveRepeation;
    }

    /*
     * 去除所有重复的字符，每个独一无二的字符只保留一个
     * */
    @Override
    public String remainUniqueString(String string) {
        if (string == null || string.trim().isEmpty()) {
            return "";
        }
        String[] strings = stringTransformStringArrays(string);
        String[] getUniqueStringToArrays = getUniqueStringToArrays(strings);
        String finallString = stringArraysTransformStringAndRemoveNull(getUniqueStringToArrays);
        return finallString;
    }

    /*
     * 将string转化为string[]
     * */
    private static String[] stringTransformStringArrays(String string) {
        String[] stringArr = new String[string.length()];
        for (int i = 0; i < stringArr.length; i++) {
            stringArr[i] = String.valueOf(string.charAt(i));
        }
        return stringArr;
    }

    /*
     * 得到所有重复的字符的索引位置 ， 通过前面以一个字符是否等于后面一个字符判断
     * */
    private static int[] getRepeationStringIndex(String[] stringArr) {
        int getRepeationPositionIndex = 0;
        int[] getRepeationPosition = new int[stringArr.length];
        for (int j = 0; j < stringArr.length - 1; j++) { //这个地方要让stringArr.length - 1 不然会出界因为 j+1
            if (stringArr[j].equals(stringArr[j + 1])) {
                getRepeationPosition[getRepeationPositionIndex] = j + 1;
                getRepeationPositionIndex++;
            }
        }
        return getRepeationPosition;
    }

    /*
     * 这里是获得重复字符的总数，方便后续创建新数组设置长度
     * */
    private static int getRepeationtotal(int[] getRepeationStringIndex) {
        int total = 0;
        for (int i = 0; i < getRepeationStringIndex.length; i++) {
            if (getRepeationStringIndex[i] != 0) {
                total++;
            }
        }
        return total;
    }

    /*
     * 这里是核心算法：通过重复字符的具体位置，先遍历原来的数组，如果遍历原数组时索引等于某个重复索引（
     * 判断条件可参考方法iIsMatchArraysElement）那么就跳过继续i++，反之就用newStringArr接收字符。
     * */
    private static String removeRepeationStringByIndex(String[] stringArr, int[] getRepeationStringIndex, int repeationTotal) {
        String[] newStringArr = new String[stringArr.length - repeationTotal - 1];
        int index = 0; //这里的index是用来单独遍历getRepeationStringIndex数组的
        int newStringArrIndex = 0;
        for (int i = 0; i < stringArr.length; i++) {
            if (iIsMatchArraysElement(i, getRepeationStringIndex)) {
                index++;
            } else {
                newStringArr[newStringArrIndex] = stringArr[i];
                newStringArrIndex++;
            }
        }
        String string = stringArraysTransfromString(newStringArr);
        return string;
    }

    /*
     * 将string[] 转化为stirng类型
     * */
    private static String stringArraysTransfromString(String[] stringArrays) {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < stringArrays.length; i++) {
            stringBuilder.append(stringArrays[i]);
        }
        return stringBuilder.toString();
    }

    //判断i索引是不是等于getRepeationStringIndex中的任何一个元素
    private static boolean iIsMatchArraysElement(int currentInedx, int[] repeationPositions) {
        for (int repeationPosition : repeationPositions) {
            if (currentInedx == repeationPosition) {
                return true;
            }
        }
        return false;
    }

    /*
     * 将每个唯一的字符通过判断放进一个数组里面
     * */
    private static String[] getUniqueStringToArrays(String[] strings) {
        int newStringArrIndex = 0;  //手动索引
        String[] newStringArr = new String[strings.length];
        for (int i = 0; i < strings.length; i++) {
            if (!stringsIsContainString(strings[i], newStringArr)) {
                newStringArr[newStringArrIndex] = strings[i];
                newStringArrIndex++;
            }
        }
        return newStringArr;
    }

    /*
     * 因为getUniqueStringToArrays方法中处理新数组大小不方便，这个方法将新数组多余的
     * 元素（null）给去除掉 ,并且转化为String类型
     * */
    private static String stringArraysTransformStringAndRemoveNull(String[] strings) {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < strings.length; i++) {
            if (strings[i] == null) {
            } else {
                stringBuilder.append(strings[i]);
            }
        }
        return stringBuilder.toString();
    }

    /*
     * 这里判断原数组的每个元素是否等于新数组的元素
     * 如果等于返回true如果不等于返回false
     * */
    private static boolean stringsIsContainString(String string, String[] strings) {
        for (String stringsElement : strings) {
            if (string.equals(stringsElement)) {
                return true;
            }
        }
        return false;
    }

    /*
     * 以下为反转字符串
     * 主方法为：reverseMainMethod
     * */

    //反转主方法
    @Override
    public String reverseMainMethod(String string) {
        if (string == null || string.trim().isEmpty()) {
            return "";
        }
        char[] chars = stringTransformCharArrays(string);
        String reverseResult = reverseCharArraysToString(chars);
        return reverseResult;
    }

    /*
     * 将string转化为char数组
     * */
    private static char[] stringTransformCharArrays(String string) {
        char[] charArr = new char[string.length()];
        for (int i = 0; i < string.length(); i++) {
            charArr[i] = string.charAt(i);
        }
        return charArr;
    }

    /*
     * 将char数组反向遍历，顺便用String接收（+=）char数组的每一个元素
     * */
    private static String reverseCharArraysToString(char[] charArr) {
        StringBuilder getReverseString = new StringBuilder();
        int stringArrIndex = 0;
        for (int i = charArr.length - 1; i >= 0; i--) {
            getReverseString.append(charArr[i]);
        }
        return getReverseString.toString();
    }

    /*
     * 以下为阿拉伯数字转为中文大写金额（十亿量级）
     * */

    private static final String[] ROMAN_NUMBER = new String[]{" ", "Ⅰ", "Ⅱ", "Ⅲ", "Ⅳ", "Ⅴ", "Ⅵ", "Ⅶ", "Ⅷ", "Ⅸ"};
    private static final String[] MONEY_CHINESE_BIGCASE = new String[]{"零", "壹", "贰", "叁", "肆", "伍", "陆", "柒", "捌", "玖"};
    private static final String[] MATCH_CHINESE_BIGCASE = new String[]{"拾", "亿", "仟", "佰", "拾", "万", "仟", "佰", "拾", "圆"};

    @Override
    public String fullWritingFormOfChineseStandardCapitalAmountNumerals(String number) {
        if (number == null || number.trim().isEmpty()) {
            return "";
        }
        String money = chineseBigCasePolicyFormat_Dynamic(number).toString();
        return combineChineseBigZero(money);
    }

    @Override
    public String AbbreviatedWritingFormOfChineseStandardCapitalAmountNumerals(String number) {
        if (number == null || number.trim().isEmpty()) {
            return "";
        }
        return chineseBigCasePolicyFormat_Dynamic(number).toString();
    }

    private static String[] splitAndPrintCorresponding_ChineseBigCase(String inputMoney) {
        int[] MoneyArray = new int[inputMoney.length()];
        String[] getEndingMoney = new String[inputMoney.length()];

        for (int i = 0; i < inputMoney.length(); i++) {
            MoneyArray[i] = Integer.parseInt(String.valueOf(inputMoney.charAt(i)));
            for (int j = MoneyArray[i]; j <= MoneyArray[i]; j++) {
                getEndingMoney[i] = MONEY_CHINESE_BIGCASE[j];
            }
        }
        return getEndingMoney;
    }

    private static String[] addZero(String[] splitAndPrintCorresponding_ChineseBigCase) {
        int lengthDifference = 10 - splitAndPrintCorresponding_ChineseBigCase.length;
        String[] addZero = new String[splitAndPrintCorresponding_ChineseBigCase.length + lengthDifference];
        if (splitAndPrintCorresponding_ChineseBigCase.length < 10) {
            int i;
            for (i = 0; i < lengthDifference; ++i) {
                addZero[i] = "零";
            }
            for (i = 0; i < splitAndPrintCorresponding_ChineseBigCase.length; ++i) {
                addZero[i + lengthDifference] = splitAndPrintCorresponding_ChineseBigCase[i];
            }
        }
        return addZero;
    }

    //动态转换方法二
    private static String[] flexibleBigcaseString_Pro(String[] splitAndPrintCorresponding_ChineseBigCase) {
        String[] reverse_MATCH_CHINESE_BIGCASE = new String[splitAndPrintCorresponding_ChineseBigCase.length];
        int reverse_Index = 0;

        for (int i = MATCH_CHINESE_BIGCASE.length - 1; i >= MATCH_CHINESE_BIGCASE.length -
                splitAndPrintCorresponding_ChineseBigCase.length; i--) {
            reverse_MATCH_CHINESE_BIGCASE[reverse_Index] = MATCH_CHINESE_BIGCASE[i];
            reverse_Index++;
        }
        return attach_After_Reverse(splitAndPrintCorresponding_ChineseBigCase, reverse_MATCH_CHINESE_BIGCASE);
    }

    private static String[] attach_After_Reverse(String[] splitAndPrintCorresponding_ChineseBigCase, String[] reverse_MATCH_CHINESE_BIGCASE) {
        String[] endAttachStringArrary = new String[splitAndPrintCorresponding_ChineseBigCase.length];
        int splitAndPrintCorresponding_ChineseBigCase_index = 0;

        for (int i = reverse_MATCH_CHINESE_BIGCASE.length - 1; i >= 0; i--) {
            endAttachStringArrary[splitAndPrintCorresponding_ChineseBigCase_index] =
                    splitAndPrintCorresponding_ChineseBigCase[splitAndPrintCorresponding_ChineseBigCase_index] +
                            reverse_MATCH_CHINESE_BIGCASE[i];
            splitAndPrintCorresponding_ChineseBigCase_index++;
        }
        return endAttachStringArrary;
    }

    //获得动态转化
    private static StringBuilder chineseBigCasePolicyFormat_Dynamic(String money) {
        String[] getChineseBigCase_Arrary = splitAndPrintCorresponding_ChineseBigCase(money);
        String[] getDoubleArrary = flexibleBigcaseString_Pro(getChineseBigCase_Arrary);
        StringBuilder getchineseBigCasePolicyFormat_Dynamic_String = new StringBuilder();

        for (int i = 0; i < getDoubleArrary.length; i++) {
            getchineseBigCasePolicyFormat_Dynamic_String.append(getDoubleArrary[i]);
        }
        return getchineseBigCasePolicyFormat_Dynamic_String;
    }


    private static String chineseBigCasePolicyFormat_Dynamic_Main(String money) {
        if (money == null || money.trim().isEmpty()) {
            throw new IllegalArgumentException("Input number can't empty!!");
        } else {
            return chineseBigCasePolicyFormat_Dynamic(money).toString();
        }
    }

    private static String chineseBigCasePolicyFormat_Billion(String money) {
        String stringMoney = String.valueOf(money);
        String[] splitandprintcorresponding_chinesebigcase = splitAndPrintCorresponding_ChineseBigCase(stringMoney);
        String[] completeMoney = addZero(splitandprintcorresponding_chinesebigcase);
        StringBuilder stringBuilder = new StringBuilder();

        for (int i = 0; i < completeMoney.length; ++i) {
            stringBuilder.append(completeMoney[i]).append(MATCH_CHINESE_BIGCASE[i]);
        }
        return stringBuilder.toString();
    }

    private static String combineChineseBigZero(String NumberToChineseNumMain_Dynamic) {//壹亿叁仟零佰零拾叁万零仟壹佰零拾叁圆
        String result = NumberToChineseNumMain_Dynamic;
        for (int i = result.length() - 1; i >= 0; i--) {
            if (result.charAt(i) == '零' && result.charAt(i - 2) == '零' && result.charAt(i - 4) == '零') {
                int[] getZeroIndex = new int[]{i, i + 1, i - 2, i - 2 + 1, i - 4, i - 4 + 1};
                result = getTweZeroAndProcessDeleteZero(result, getZeroIndex);
                i = result.length() - 1;
            } else if (result.charAt(i) == '零' && result.charAt(i - 2) == '零') {
                int[] getZeroIndex = new int[]{i, i + 1, i - 2, i - 2 + 1};
                result = getTweZeroAndProcessDeleteZero(result, getZeroIndex);
                i = result.length() - 1;
            } else if (result.charAt(i) == '佰' && result.charAt(i - 1) != '零'
                    && result.charAt(i - 3) == '零' && result.charAt(i + 2) == '零') {
                int[] getZeroIndex = new int[]{};
            }
        }
        return result;
    }

    //壹拾捌万零仟零佰玖拾贰圆
    //[6, 4, 7, 5]
    private static String getTweZeroAndProcessDeleteZero(String NumberToChineseNumMain_Dynamic, int[] getZeroIndex) {
        StringBuilder stringBuilder = new StringBuilder();
        if (getZeroIndex.length == 4) {
            System.out.println(4);
            for (int i = 0; i < NumberToChineseNumMain_Dynamic.length(); i++) {
                if (i == getZeroIndex[0] || i == getZeroIndex[1] || i == getZeroIndex[2]) {
                    stringBuilder.append("");
                } else if (i == getZeroIndex[3]) {
                    stringBuilder.append("零");
                } else {
                    stringBuilder.append(NumberToChineseNumMain_Dynamic.charAt(i));
                    System.out.println("遍历的char为" + NumberToChineseNumMain_Dynamic.charAt(i));
                }
            }
            return stringBuilder.toString();
        } else if (getZeroIndex.length == 6) {
            System.out.println(6);
            for (int i = 0; i < NumberToChineseNumMain_Dynamic.length(); i++) {
                if (i == getZeroIndex[0] || i == getZeroIndex[1] || i == getZeroIndex[2] || i == getZeroIndex[3] || i == getZeroIndex[4]) {
                    stringBuilder.append("");
                } else if (i == getZeroIndex[5]) {
                    stringBuilder.append("零");
                } else {
                    stringBuilder.append(NumberToChineseNumMain_Dynamic.charAt(i));
                    System.out.println("遍历的char为" + NumberToChineseNumMain_Dynamic.charAt(i));
                }
            }
            return stringBuilder.toString();
        } else {
            return NumberToChineseNumMain_Dynamic;
        }
    }

    /*
     * 这里是substring截取字符串重写与改进版
     * */

    /*
     * 这里通过准确的字符串输入，来截取字符串后面的字符串
     * 假设要截取的是 ---> “今天的天气格外好，我打算去图书馆借一本 Java 编程相关的书，顺便买一杯冰美式。”
     * 目标字符串：---> “借一本”
     * */
    @Override
    public String substring(String originString, String substringTargetString) {
        if (originString == null || originString.trim().isEmpty()) {
            return "";
        }
        String string = matchForeachAndTargetString(originString, substringTargetString);
        return string;
    }

    @Override
    public String substring(String originString, String substringTargetString , int substringLength) {
        if (originString == null || originString.trim().isEmpty()) {
            return "";
        }
        String string = matchForeachAndTargetString(originString, substringTargetString , substringLength);
        return string;
    }

    /*
    * 这里是substring的重载，可以指定substringTargetString后面要截取的非空格字符串的长度
    *
    * */
    @Override
    public String substringIgnoreSpace(String originString, String substringTargetString , int substringLength) {
        if (originString == null || originString.trim().isEmpty()) {
            return "";
        }
        String removeSpaceAfterRemoveSpace = removeSpaceHandle(originString);
        String string = matchForeachAndTargetStringIgnoreSpace(removeSpaceAfterRemoveSpace, substringTargetString , substringLength);
        return string;
    }


    /*
    *这里是通过 目标字符串 的首尾两个字符来与原字符串进行对比，如果目标字符串首位与
    * 源字符串遍历同等长度的首位字符串相等那么，就使用 isEqualsStringAndStringEqualLength
    * 方法进行判断这两段字符串是否完全相等，如果完全相等，那么就使用截取方法substring进行字符截取。
    * @Method:matchForeachAndTargetString  @Param:originString  @Param:target
    * 解释：这个方法是截取目标字符串后面的所有字符串
    * */
    private static String matchForeachAndTargetString(String originString, String target) {
        int difference = target.length() - 1;  //这里是要在遍历i时 得到i与目标字符串同长的末尾的字符串索引  那么案例是 3
        for (int i = 0; i < originString.length(); i++) {
            if ((i + difference) < originString.length() && originString.charAt(i)
                    == target.charAt(0) && originString.charAt(i + difference) == target.charAt(difference)) {
                //这里两个端点都匹配的话就，进一步判断是不是全部都匹配
                String substringOriginString = substringHandle(originString, i, i + difference);
                if (isEqualsStringAndStringEqualLength(substringOriginString, target)) {
                    //如果还相等的话就从i + difference的位置截取
                    return substringHandle(originString, i + difference);
                }
            }
        }
        return originString;
    }

    /*
    * @Method:matchForeachAndTargetString  @Param:originString  @Param:target  @Param:substringLength
    * 解释：这个方法是用来截取目标字符串后面的指定长度的字符串
    * */
    private static String matchForeachAndTargetStringIgnoreSpace(String originString, String target , int substringLength) {
        int difference = target.length() - 1;  //这里是要在遍历i时 得到i与目标字符串同长的末尾的字符串索引  那么案例是 3
        for (int i = 0; i < originString.length(); i++) {
            if ((i + difference) < originString.length() && originString.charAt(i)
                    == target.charAt(0) && originString.charAt(i + difference) == target.charAt(difference)) {
                //这里两个端点都匹配的话就，进一步判断是不是全部都匹配
                String substringOriginString = substringHandle(originString, i, i + difference);
                if (isEqualsStringAndStringEqualLength(substringOriginString, target)) {
                    //如果还相等的话就从i + difference的位置截取
                    return substringHandle(originString, i + target.length(), (i + difference) + substringLength);
                }
            }
        }
        return originString;
    }

    private static String matchForeachAndTargetString(String originString, String target , int substringLength) {
        int difference = target.length() - 1;  //这里是要在遍历i时 得到i与目标字符串同长的末尾的字符串索引  那么案例是 3
        for (int i = 0; i < originString.length(); i++) {
            if ((i + difference) < originString.length() && originString.charAt(i)
                    == target.charAt(0) && originString.charAt(i + difference) == target.charAt(difference)) {
                //这里两个端点都匹配的话就，进一步判断是不是全部都匹配
                String substringOriginString = substringHandle(originString, i, i + difference);
                if (isEqualsStringAndStringEqualLength(substringOriginString, target)) {
                    //如果还相等的话就从i + difference的位置截取
                    return substringHandle(originString, i + target.length(), (i + difference) + substringLength);
                }
            }
        }
        return originString;
    }

    /*
     * 这里手写substring通过索引截取后面的字符串,那么这里的substringStart，是不包含substringStart的位置的
     * 也算是原版substring的 -> 变体改版
     * */
    private static String substringHandle(String originString, int substringStart) { //示例substringStart为 18
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < originString.length(); i++) {
            if (substringStart < i) { //当substringStart = 18 ，i > 18时，开始获取字符串
                stringBuilder.append(originString.charAt(i));
            }
        }
        return stringBuilder.toString();
    }

    @Override
    public String substring(String originString, int substringStart){
        if (originString == null || originString.trim().isEmpty()) {
            return "";
        }
        return substringHandle(originString , substringStart);
    }

    /*
    * 这里是通过开始索引和最后索引来截取字符串
    * 开始索引和最后索引是闭区间，包含在内
    * */
    private static String substringHandle(String originString , int substringStart , int substringEnd){
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < originString.length(); i++) {
            if (i >= substringStart && i <= substringEnd){
                stringBuilder.append(originString.charAt(i));
            }
        }
        return stringBuilder.toString();
    }

    @Override
    public String substring(String originString , int substringStart , int substringEnd){
        if (originString == null || originString.trim().isEmpty()) {
            return "";
        }
        return substringHandle(originString, substringStart, substringEnd);
    }

    /*
     * 这里是判断同等长度的字符串是否每个元素都相等
     * */
    private static boolean isEqualsStringAndStringEqualLength(String string1, String string2) {
        return string1.equals(string2);
    }

    /*
    * 这里将字符串去除空格后打印
    * */
    public String removeSpaceHandle(String string){
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; i < string.length(); i++) {
            if (string.charAt(i) != ' '){
                stringBuilder.append(string.charAt(i));
            }
        }
        return stringBuilder.toString();
    }

    @Override
    public String removeSpace(String string){
        return removeSpaceHandle(string);
    }

}
