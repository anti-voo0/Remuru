package org.apache.log4j.or;

import org.apache.log4j.Layout;

/* JADX INFO: loaded from: classes7.dex */
public class ThreadGroupRenderer implements ObjectRenderer {
    @Override // org.apache.log4j.or.ObjectRenderer
    public String doRender(Object obj) {
        if (!(obj instanceof ThreadGroup)) {
            try {
                return obj.toString();
            } catch (Exception e10) {
                return e10.toString();
            }
        }
        StringBuffer stringBuffer = new StringBuffer("java.lang.ThreadGroup[name=");
        ThreadGroup threadGroup = (ThreadGroup) obj;
        stringBuffer.append(threadGroup.getName());
        stringBuffer.append(", maxpri=");
        stringBuffer.append(threadGroup.getMaxPriority());
        stringBuffer.append("]");
        int iActiveCount = threadGroup.activeCount();
        Thread[] threadArr = new Thread[iActiveCount];
        threadGroup.enumerate(threadArr);
        for (int i10 = 0; i10 < iActiveCount; i10++) {
            stringBuffer.append(Layout.LINE_SEP);
            stringBuffer.append("   Thread=[");
            stringBuffer.append(threadArr[i10].getName());
            stringBuffer.append(",");
            stringBuffer.append(threadArr[i10].getPriority());
            stringBuffer.append(",");
            stringBuffer.append(threadArr[i10].isDaemon());
            stringBuffer.append("]");
        }
        return stringBuffer.toString();
    }
}