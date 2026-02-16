package strings;

import java.util.ArrayList;
import java.util.List;

public class Subsequence {
    public static void main(String[] args) {
        String str = "abc";
        System.out.println(subSeqRet("", str));
        subSeq("", "");

        List<String> subSequences = new ArrayList<>();
        subSeqList("", str, subSequences);
        System.out.println(subSequences);


    }

    static void subSeq(String subSeq, String str) {

        if(str.isEmpty()) {
            System.out.println(subSeq);
            return;
        }

        char ch = str.charAt(0);
        subSeq(subSeq, str.substring(1));
        subSeq(subSeq + ch, str.substring(1));

    }

    static ArrayList<String> subSeqRet(String p, String up) {
        if(up.isEmpty())  {
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }

        ArrayList<String> pick = subSeqRet(p + up.charAt(0), up.substring(1));
        ArrayList<String> noPick = subSeqRet(p, up.substring(1));

        pick.addAll(noPick);
        return pick;

    }

    static void subSeqList(String p, String up, List<String> list) {
        if(up.isEmpty())  {
            list.add(p);
            return;
        }

        subSeqList(p + up.charAt(0), up.substring(1), list);
        subSeqList(p, up.substring(1), list);
    }
}
