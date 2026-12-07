package org.apache.log4j;

import androidx.appcompat.app.h;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.Writer;
import org.apache.log4j.helpers.LogLog;
import org.apache.log4j.helpers.QuietWriter;
import org.apache.log4j.spi.ErrorHandler;

/* JADX INFO: loaded from: classes7.dex */
public class FileAppender extends WriterAppender {
    protected int bufferSize;
    protected boolean bufferedIO;
    protected boolean fileAppend;
    protected String fileName;

    public FileAppender() {
        this.fileAppend = true;
        this.fileName = null;
        this.bufferedIO = false;
        this.bufferSize = 8192;
    }

    @Override // org.apache.log4j.WriterAppender, org.apache.log4j.AppenderSkeleton, org.apache.log4j.spi.OptionHandler
    public void activateOptions() {
        String str = this.fileName;
        if (str == null) {
            LogLog.warn("File option not set for appender [" + this.name + "].");
            LogLog.warn("Are you using FileAppender instead of ConsoleAppender?");
            return;
        }
        try {
            setFile(str, this.fileAppend, this.bufferedIO, this.bufferSize);
        } catch (IOException e10) {
            ErrorHandler errorHandler = this.errorHandler;
            StringBuilder sb2 = new StringBuilder("setFile(");
            sb2.append(this.fileName);
            sb2.append(",");
            errorHandler.error(h.a(sb2, this.fileAppend, ") call failed."), e10, 4);
        }
    }

    protected void closeFile() {
        QuietWriter quietWriter = this.qw;
        if (quietWriter != null) {
            try {
                quietWriter.close();
            } catch (IOException e10) {
                if (e10 instanceof InterruptedIOException) {
                    Thread.currentThread().interrupt();
                }
                LogLog.error("Could not close " + this.qw, e10);
            }
        }
    }

    public boolean getAppend() {
        return this.fileAppend;
    }

    public int getBufferSize() {
        return this.bufferSize;
    }

    public boolean getBufferedIO() {
        return this.bufferedIO;
    }

    public String getFile() {
        return this.fileName;
    }

    @Override // org.apache.log4j.WriterAppender
    protected void reset() {
        closeFile();
        this.fileName = null;
        super.reset();
    }

    public void setAppend(boolean z10) {
        this.fileAppend = z10;
    }

    public void setBufferSize(int i10) {
        this.bufferSize = i10;
    }

    public void setBufferedIO(boolean z10) {
        this.bufferedIO = z10;
        if (z10) {
            this.immediateFlush = false;
        }
    }

    public void setFile(String str) {
        this.fileName = str.trim();
    }

    protected void setQWForFiles(Writer writer) {
        this.qw = new QuietWriter(writer, this.errorHandler);
    }

    public synchronized void setFile(String str, boolean z10, boolean z11, int i10) throws IOException {
        FileOutputStream fileOutputStream;
        try {
            LogLog.debug("setFile called: " + str + ", " + z10);
            if (z11) {
                setImmediateFlush(false);
            }
            reset();
            try {
                fileOutputStream = new FileOutputStream(str, z10);
            } catch (FileNotFoundException e10) {
                String parent = new File(str).getParent();
                if (parent != null) {
                    File file = new File(parent);
                    if (!file.exists() && file.mkdirs()) {
                        fileOutputStream = new FileOutputStream(str, z10);
                    } else {
                        throw e10;
                    }
                } else {
                    throw e10;
                }
            }
            Writer writerCreateWriter = createWriter(fileOutputStream);
            if (z11) {
                writerCreateWriter = new BufferedWriter(writerCreateWriter, i10);
            }
            setQWForFiles(writerCreateWriter);
            this.fileName = str;
            this.fileAppend = z10;
            this.bufferedIO = z11;
            this.bufferSize = i10;
            writeHeader();
            LogLog.debug("setFile ended");
        } catch (Throwable th) {
            throw th;
        }
    }

    public FileAppender(Layout layout, String str, boolean z10, boolean z11, int i10) throws IOException {
        this.fileAppend = true;
        this.fileName = null;
        this.bufferedIO = false;
        this.bufferSize = 8192;
        this.layout = layout;
        setFile(str, z10, z11, i10);
    }

    public FileAppender(Layout layout, String str, boolean z10) throws IOException {
        this.fileAppend = true;
        this.fileName = null;
        this.bufferedIO = false;
        this.bufferSize = 8192;
        this.layout = layout;
        setFile(str, z10, false, 8192);
    }

    public FileAppender(Layout layout, String str) throws IOException {
        this(layout, str, true);
    }
}