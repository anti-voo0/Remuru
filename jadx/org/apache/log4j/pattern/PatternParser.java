package org.apache.log4j.pattern;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.log4j.helpers.Loader;
import org.apache.log4j.helpers.LogLog;

/* JADX INFO: loaded from: classes7.dex */
public final class PatternParser {
    private static final int CONVERTER_STATE = 1;
    private static final int DOT_STATE = 3;
    private static final char ESCAPE_CHAR = '%';
    private static final Map FILENAME_PATTERN_RULES;
    private static final int LITERAL_STATE = 0;
    private static final int MAX_STATE = 5;
    private static final int MIN_STATE = 4;
    private static final Map PATTERN_LAYOUT_RULES;

    private static class ReadOnlyMap implements Map {
        private final Map map;

        public ReadOnlyMap(Map map) {
            this.map = map;
        }

        @Override // java.util.Map
        public void clear() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Map
        public boolean containsKey(Object obj) {
            return this.map.containsKey(obj);
        }

        @Override // java.util.Map
        public boolean containsValue(Object obj) {
            return this.map.containsValue(obj);
        }

        @Override // java.util.Map
        public Set entrySet() {
            return this.map.entrySet();
        }

        @Override // java.util.Map
        public Object get(Object obj) {
            return this.map.get(obj);
        }

        @Override // java.util.Map
        public boolean isEmpty() {
            return this.map.isEmpty();
        }

        @Override // java.util.Map
        public Set keySet() {
            return this.map.keySet();
        }

        @Override // java.util.Map
        public Object put(Object obj, Object obj2) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Map
        public void putAll(Map map) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Map
        public Object remove(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Map
        public int size() {
            return this.map.size();
        }

        @Override // java.util.Map
        public Collection values() {
            return this.map.values();
        }
    }

    static {
        HashMap map = new HashMap(17);
        map.put("c", LoggerPatternConverter.class);
        map.put("logger", LoggerPatternConverter.class);
        map.put("C", ClassNamePatternConverter.class);
        map.put("class", ClassNamePatternConverter.class);
        map.put("d", DatePatternConverter.class);
        map.put("date", DatePatternConverter.class);
        map.put("F", FileLocationPatternConverter.class);
        map.put("file", FileLocationPatternConverter.class);
        map.put("l", FullLocationPatternConverter.class);
        map.put("L", LineLocationPatternConverter.class);
        map.put("line", LineLocationPatternConverter.class);
        map.put("m", MessagePatternConverter.class);
        map.put("message", MessagePatternConverter.class);
        map.put("n", LineSeparatorPatternConverter.class);
        map.put("M", MethodLocationPatternConverter.class);
        map.put("method", MethodLocationPatternConverter.class);
        map.put("p", LevelPatternConverter.class);
        map.put("level", LevelPatternConverter.class);
        map.put("r", RelativeTimePatternConverter.class);
        map.put("relative", RelativeTimePatternConverter.class);
        map.put("t", ThreadPatternConverter.class);
        map.put("thread", ThreadPatternConverter.class);
        map.put("x", NDCPatternConverter.class);
        map.put("ndc", NDCPatternConverter.class);
        map.put("X", PropertiesPatternConverter.class);
        map.put("properties", PropertiesPatternConverter.class);
        map.put("sn", SequenceNumberPatternConverter.class);
        map.put("sequenceNumber", SequenceNumberPatternConverter.class);
        map.put("throwable", ThrowableInformationPatternConverter.class);
        PATTERN_LAYOUT_RULES = new ReadOnlyMap(map);
        HashMap map2 = new HashMap(4);
        map2.put("d", FileDatePatternConverter.class);
        map2.put("date", FileDatePatternConverter.class);
        map2.put("i", IntegerPatternConverter.class);
        map2.put("index", IntegerPatternConverter.class);
        FILENAME_PATTERN_RULES = new ReadOnlyMap(map2);
    }

    private PatternParser() {
    }

    private static PatternConverter createConverter(String str, StringBuffer stringBuffer, Map map, Map map2, List list) {
        Class clsLoadClass;
        String strSubstring = str;
        Object obj = null;
        for (int length = str.length(); length > 0 && obj == null; length--) {
            strSubstring = strSubstring.substring(0, length);
            if (map != null) {
                obj = map.get(strSubstring);
            }
            if (obj == null && map2 != null) {
                obj = map2.get(strSubstring);
            }
        }
        if (obj == null) {
            LogLog.error("Unrecognized format specifier [" + str + "]");
            return null;
        }
        if (obj instanceof Class) {
            clsLoadClass = (Class) obj;
        } else {
            if (!(obj instanceof String)) {
                LogLog.warn("Bad map entry for conversion pattern %" + strSubstring + ".");
                return null;
            }
            try {
                clsLoadClass = Loader.loadClass((String) obj);
            } catch (ClassNotFoundException e10) {
                LogLog.warn("Class for conversion pattern %" + strSubstring + " not found", e10);
                return null;
            }
        }
        try {
            Object objInvoke = clsLoadClass.getMethod("newInstance", String[].class).invoke(null, (String[]) list.toArray(new String[list.size()]));
            if (objInvoke instanceof PatternConverter) {
                stringBuffer.delete(0, stringBuffer.length() - (str.length() - strSubstring.length()));
                return (PatternConverter) objInvoke;
            }
            LogLog.warn("Class " + clsLoadClass.getName() + " does not extend PatternConverter.");
            return null;
        } catch (Exception e11) {
            LogLog.error("Error creating converter for ".concat(str), e11);
            try {
                PatternConverter patternConverter = (PatternConverter) clsLoadClass.newInstance();
                stringBuffer.delete(0, stringBuffer.length() - (str.length() - strSubstring.length()));
                return patternConverter;
            } catch (Exception e12) {
                LogLog.error("Error creating converter for ".concat(str), e12);
            }
        }
    }

    private static int extractConverter(char c10, String str, int i10, StringBuffer stringBuffer, StringBuffer stringBuffer2) {
        stringBuffer.setLength(0);
        if (!Character.isUnicodeIdentifierStart(c10)) {
            return i10;
        }
        stringBuffer.append(c10);
        while (i10 < str.length() && Character.isUnicodeIdentifierPart(str.charAt(i10))) {
            stringBuffer.append(str.charAt(i10));
            stringBuffer2.append(str.charAt(i10));
            i10++;
        }
        return i10;
    }

    private static int extractOptions(String str, int i10, List list) {
        int iIndexOf;
        while (i10 < str.length() && str.charAt(i10) == '{' && (iIndexOf = str.indexOf(125, i10)) != -1) {
            list.add(str.substring(i10 + 1, iIndexOf));
            i10 = iIndexOf + 1;
        }
        return i10;
    }

    private static int finalizeConverter(char c10, String str, int i10, StringBuffer stringBuffer, FormattingInfo formattingInfo, Map map, Map map2, List list, List list2) {
        StringBuffer stringBuffer2;
        StringBuffer stringBuffer3 = new StringBuffer();
        int iExtractConverter = extractConverter(c10, str, i10, stringBuffer3, stringBuffer);
        String string = stringBuffer3.toString();
        ArrayList arrayList = new ArrayList();
        int iExtractOptions = extractOptions(str, iExtractConverter, arrayList);
        PatternConverter patternConverterCreateConverter = createConverter(string, stringBuffer, map, map2, arrayList);
        if (patternConverterCreateConverter == null) {
            if (string == null || string.length() == 0) {
                stringBuffer2 = new StringBuffer("Empty conversion specifier starting at position ");
            } else {
                stringBuffer2 = new StringBuffer("Unrecognized conversion specifier [");
                stringBuffer2.append(string);
                stringBuffer2.append("] starting at position ");
            }
            stringBuffer2.append(Integer.toString(iExtractOptions));
            stringBuffer2.append(" in conversion pattern.");
            LogLog.error(stringBuffer2.toString());
            list.add(new LiteralPatternConverter(stringBuffer.toString()));
            list2.add(FormattingInfo.getDefault());
        } else {
            list.add(patternConverterCreateConverter);
            list2.add(formattingInfo);
            if (stringBuffer.length() > 0) {
                list.add(new LiteralPatternConverter(stringBuffer.toString()));
                list2.add(FormattingInfo.getDefault());
            }
        }
        stringBuffer.setLength(0);
        return iExtractOptions;
    }

    public static Map getFileNamePatternRules() {
        return FILENAME_PATTERN_RULES;
    }

    public static Map getPatternLayoutRules() {
        return PATTERN_LAYOUT_RULES;
    }

    public static void parse(String str, List list, List list2, Map map, Map map2) {
        FormattingInfo formattingInfo;
        String str2 = str;
        List list3 = list;
        List list4 = list2;
        if (str2 == null) {
            throw new NullPointerException("pattern");
        }
        StringBuffer stringBuffer = new StringBuffer(32);
        int length = str2.length();
        FormattingInfo formattingInfo2 = FormattingInfo.getDefault();
        int iFinalizeConverter = 0;
        char c10 = 0;
        while (iFinalizeConverter < length) {
            int i10 = iFinalizeConverter + 1;
            int i11 = iFinalizeConverter;
            char cCharAt = str2.charAt(i11);
            char c11 = 1;
            if (c10 == 0) {
                iFinalizeConverter = i10;
                if (iFinalizeConverter == length) {
                    stringBuffer.append(cCharAt);
                } else if (cCharAt != '%') {
                    stringBuffer.append(cCharAt);
                } else if (str2.charAt(iFinalizeConverter) != '%') {
                    if (stringBuffer.length() != 0) {
                        list3.add(new LiteralPatternConverter(stringBuffer.toString()));
                        list4.add(FormattingInfo.getDefault());
                    }
                    stringBuffer.setLength(0);
                    stringBuffer.append(cCharAt);
                    formattingInfo2 = FormattingInfo.getDefault();
                    c10 = c11;
                } else {
                    stringBuffer.append(cCharAt);
                    iFinalizeConverter = i11 + 2;
                }
            } else if (c10 != 1) {
                c11 = 5;
                if (c10 == 3) {
                    iFinalizeConverter = i10;
                    stringBuffer.append(cCharAt);
                    if (cCharAt < '0' || cCharAt > '9') {
                        LogLog.error("Error occured in position " + iFinalizeConverter + ".\n Was expecting digit, instead got char \"" + cCharAt + "\".");
                    } else {
                        str2 = str;
                        list3 = list;
                        list4 = list2;
                        formattingInfo2 = new FormattingInfo(formattingInfo2.isLeftAligned(), formattingInfo2.getMinLength(), cCharAt - '0');
                        c10 = c11;
                    }
                } else if (c10 == 4) {
                    iFinalizeConverter = i10;
                    stringBuffer.append(cCharAt);
                    if (cCharAt >= '0' && cCharAt <= '9') {
                        formattingInfo = new FormattingInfo(formattingInfo2.isLeftAligned(), (cCharAt - '0') + (formattingInfo2.getMinLength() * 10), formattingInfo2.getMaxLength());
                        str2 = str;
                        list3 = list;
                        list4 = list2;
                        formattingInfo2 = formattingInfo;
                    } else if (cCharAt == '.') {
                        str2 = str;
                        list3 = list;
                        list4 = list2;
                        c10 = 3;
                    } else {
                        list3 = list;
                        list4 = list2;
                        str2 = str;
                        iFinalizeConverter = finalizeConverter(cCharAt, str2, iFinalizeConverter, stringBuffer, formattingInfo2, map, map2, list3, list4);
                        formattingInfo2 = FormattingInfo.getDefault();
                        stringBuffer.setLength(0);
                        c10 = 0;
                    }
                } else if (c10 != 5) {
                    iFinalizeConverter = i10;
                } else {
                    stringBuffer.append(cCharAt);
                    if (cCharAt < '0' || cCharAt > '9') {
                        iFinalizeConverter = finalizeConverter(cCharAt, str2, i10, stringBuffer, formattingInfo2, map, map2, list3, list4);
                        formattingInfo2 = FormattingInfo.getDefault();
                        stringBuffer.setLength(0);
                    } else {
                        FormattingInfo formattingInfo3 = new FormattingInfo(formattingInfo2.isLeftAligned(), formattingInfo2.getMinLength(), (cCharAt - '0') + (formattingInfo2.getMaxLength() * 10));
                        iFinalizeConverter = i10;
                        formattingInfo2 = formattingInfo3;
                    }
                }
                str2 = str;
                list3 = list;
                list4 = list2;
                c10 = 0;
            } else {
                iFinalizeConverter = i10;
                stringBuffer.append(cCharAt);
                if (cCharAt == '-') {
                    str2 = str;
                    list3 = list;
                    list4 = list2;
                    formattingInfo = new FormattingInfo(true, formattingInfo2.getMinLength(), formattingInfo2.getMaxLength());
                    formattingInfo2 = formattingInfo;
                } else if (cCharAt == '.') {
                    str2 = str;
                    list3 = list;
                    list4 = list2;
                    c10 = 3;
                } else if (cCharAt < '0' || cCharAt > '9') {
                    list3 = list;
                    list4 = list2;
                    str2 = str;
                    iFinalizeConverter = finalizeConverter(cCharAt, str2, iFinalizeConverter, stringBuffer, formattingInfo2, map, map2, list3, list4);
                    formattingInfo2 = FormattingInfo.getDefault();
                    stringBuffer.setLength(0);
                    c10 = 0;
                } else {
                    str2 = str;
                    list3 = list;
                    list4 = list2;
                    formattingInfo2 = new FormattingInfo(formattingInfo2.isLeftAligned(), cCharAt - '0', formattingInfo2.getMaxLength());
                    c10 = 4;
                }
            }
        }
        if (stringBuffer.length() != 0) {
            list3.add(new LiteralPatternConverter(stringBuffer.toString()));
            list4.add(FormattingInfo.getDefault());
        }
    }
}