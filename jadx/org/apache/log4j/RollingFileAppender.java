package org.apache.log4j;

import androidx.media3.common.util.q1;
import java.io.File;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.Writer;
import org.apache.commons.io.j;
import org.apache.log4j.helpers.CountingQuietWriter;
import org.apache.log4j.helpers.LogLog;
import org.apache.log4j.helpers.OptionConverter;
import org.apache.log4j.helpers.QuietWriter;
import org.apache.log4j.spi.LoggingEvent;

/* JADX INFO: loaded from: classes7.dex */
public class RollingFileAppender extends FileAppender {
    protected int maxBackupIndex;
    protected long maxFileSize;
    private long nextRollover;

    public RollingFileAppender() {
        this.maxFileSize = 10485760L;
        this.maxBackupIndex = 1;
        this.nextRollover = 0L;
    }

    public int getMaxBackupIndex() {
        return this.maxBackupIndex;
    }

    public long getMaximumFileSize() {
        return this.maxFileSize;
    }

    public void rollOver() {
        QuietWriter quietWriter = this.qw;
        if (quietWriter != null) {
            long count = ((CountingQuietWriter) quietWriter).getCount();
            LogLog.debug("rolling over count=" + count);
            this.nextRollover = count + this.maxFileSize;
        }
        LogLog.debug("maxBackupIndex=" + this.maxBackupIndex);
        boolean z10 = true;
        if (this.maxBackupIndex > 0) {
            File file = new File(String.valueOf(this.fileName) + j.f116242a + this.maxBackupIndex);
            boolean zDelete = file.exists() ? file.delete() : true;
            for (int i10 = this.maxBackupIndex - 1; i10 >= 1 && zDelete; i10--) {
                File file2 = new File(q1.a(new StringBuilder(String.valueOf(this.fileName)), ".", i10));
                if (file2.exists()) {
                    File file3 = new File(String.valueOf(this.fileName) + j.f116242a + (i10 + 1));
                    LogLog.debug("Renaming file " + file2 + " to " + file3);
                    zDelete = file2.renameTo(file3);
                }
            }
            if (zDelete) {
                File file4 = new File(String.valueOf(this.fileName).concat(".1"));
                closeFile();
                File file5 = new File(this.fileName);
                LogLog.debug("Renaming file " + file5 + " to " + file4);
                zDelete = file5.renameTo(file4);
                if (!zDelete) {
                    try {
                        setFile(this.fileName, true, this.bufferedIO, this.bufferSize);
                    } catch (IOException e10) {
                        if (e10 instanceof InterruptedIOException) {
                            Thread.currentThread().interrupt();
                        }
                        LogLog.error("setFile(" + this.fileName + ", true) call failed.", e10);
                    }
                }
            }
            z10 = zDelete;
        }
        if (z10) {
            try {
                setFile(this.fileName, false, this.bufferedIO, this.bufferSize);
                this.nextRollover = 0L;
            } catch (IOException e11) {
                if (e11 instanceof InterruptedIOException) {
                    Thread.currentThread().interrupt();
                }
                LogLog.error("setFile(" + this.fileName + ", false) call failed.", e11);
            }
        }
    }

    @Override // org.apache.log4j.FileAppender
    public synchronized void setFile(String str, boolean z10, boolean z11, int i10) throws IOException {
        super.setFile(str, z10, this.bufferedIO, this.bufferSize);
        if (z10) {
            ((CountingQuietWriter) this.qw).setCount(new File(str).length());
        }
    }

    public void setMaxBackupIndex(int i10) {
        this.maxBackupIndex = i10;
    }

    public void setMaxFileSize(String str) {
        this.maxFileSize = OptionConverter.toFileSize(str, this.maxFileSize + 1);
    }

    public void setMaximumFileSize(long j10) {
        this.maxFileSize = j10;
    }

    @Override // org.apache.log4j.FileAppender
    protected void setQWForFiles(Writer writer) {
        this.qw = new CountingQuietWriter(writer, this.errorHandler);
    }

    @Override // org.apache.log4j.WriterAppender
    protected void subAppend(LoggingEvent loggingEvent) {
        QuietWriter quietWriter;
        super.subAppend(loggingEvent);
        if (this.fileName == null || (quietWriter = this.qw) == null) {
            return;
        }
        long count = ((CountingQuietWriter) quietWriter).getCount();
        if (count < this.maxFileSize || count < this.nextRollover) {
            return;
        }
        rollOver();
    }

    public RollingFileAppender(Layout layout, String str, boolean z10) throws IOException {
        super(layout, str, z10);
        this.maxFileSize = 10485760L;
        this.maxBackupIndex = 1;
        this.nextRollover = 0L;
    }

    public RollingFileAppender(Layout layout, String str) throws IOException {
        super(layout, str);
        this.maxFileSize = 10485760L;
        this.maxBackupIndex = 1;
        this.nextRollover = 0L;
    }
}