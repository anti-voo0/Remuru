package org.apache.log4j.helpers;

import java.io.Writer;
import org.apache.log4j.spi.ErrorHandler;

/* JADX INFO: loaded from: classes7.dex */
public class SyslogQuietWriter extends QuietWriter {
    int level;
    int syslogFacility;

    public SyslogQuietWriter(Writer writer, int i10, ErrorHandler errorHandler) {
        super(writer, errorHandler);
        this.syslogFacility = i10;
    }

    public void setLevel(int i10) {
        this.level = i10;
    }

    public void setSyslogFacility(int i10) {
        this.syslogFacility = i10;
    }

    @Override // org.apache.log4j.helpers.QuietWriter, java.io.Writer
    public void write(String str) {
        super.write("<" + (this.syslogFacility | this.level) + ">" + str);
    }
}