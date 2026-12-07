package kotlin.io.path;

import java.io.IOException;
import java.net.URI;
import java.nio.file.CopyOption;
import java.nio.file.DirectoryStream;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.FileStore;
import java.nio.file.FileVisitOption;
import java.nio.file.FileVisitor;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileAttribute;
import java.nio.file.attribute.FileAttributeView;
import java.nio.file.attribute.FileTime;
import java.nio.file.attribute.PosixFilePermission;
import java.nio.file.attribute.UserPrincipal;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.ReplaceWith;
import kotlin.SinceKotlin;
import kotlin.Unit;
import kotlin.WasExperimental;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptySet;
import kotlin.collections.SetsKt;
import kotlin.internal.InlineOnly;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.text.StringsKt;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: PathUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000Ô\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\u001a\u0014\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u0087\b¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0014\u0010\u0004\u001a\u00020\u0003*\u00020\u0000H\u0087\b¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u001b\u0010\t\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\t\u0010\b\u001a\u001d\u0010\n\u001a\u0004\u0018\u00010\u0000*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\n\u0010\b\u001a&\u0010\u000e\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\r\u001a\u00020\fH\u0087\b¢\u0006\u0004\b\u000e\u0010\u000f\u001a0\u0010\u0013\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00002\u0012\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00110\u0010\"\u00020\u0011H\u0087\b¢\u0006\u0004\b\u0013\u0010\u0014\u001a(\u0010\u0016\u001a\u00020\f*\u00020\u00002\u0012\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00150\u0010\"\u00020\u0015H\u0087\b¢\u0006\u0004\b\u0016\u0010\u0017\u001a(\u0010\u0018\u001a\u00020\f*\u00020\u00002\u0012\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00150\u0010\"\u00020\u0015H\u0087\b¢\u0006\u0004\b\u0018\u0010\u0017\u001a(\u0010\u0019\u001a\u00020\f*\u00020\u00002\u0012\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00150\u0010\"\u00020\u0015H\u0087\b¢\u0006\u0004\b\u0019\u0010\u0017\u001a(\u0010\u001a\u001a\u00020\f*\u00020\u00002\u0012\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00150\u0010\"\u00020\u0015H\u0087\b¢\u0006\u0004\b\u001a\u0010\u0017\u001a\u0014\u0010\u001b\u001a\u00020\f*\u00020\u0000H\u0087\b¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0014\u0010\u001d\u001a\u00020\f*\u00020\u0000H\u0087\b¢\u0006\u0004\b\u001d\u0010\u001c\u001a\u0014\u0010\u001e\u001a\u00020\f*\u00020\u0000H\u0087\b¢\u0006\u0004\b\u001e\u0010\u001c\u001a\u0014\u0010\u001f\u001a\u00020\f*\u00020\u0000H\u0087\b¢\u0006\u0004\b\u001f\u0010\u001c\u001a\u0014\u0010 \u001a\u00020\f*\u00020\u0000H\u0087\b¢\u0006\u0004\b \u0010\u001c\u001a\u001c\u0010\"\u001a\u00020\f*\u00020\u00002\u0006\u0010!\u001a\u00020\u0000H\u0087\b¢\u0006\u0004\b\"\u0010#\u001a#\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00000%*\u00020\u00002\b\b\u0002\u0010$\u001a\u00020\u0003H\u0007¢\u0006\u0004\b&\u0010'\u001aA\u0010,\u001a\u00028\u0000\"\u0004\b\u0000\u0010(*\u00020\u00002\b\b\u0002\u0010$\u001a\u00020\u00032\u0018\u0010+\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00000*\u0012\u0004\u0012\u00028\u00000)H\u0087\bø\u0001\u0000¢\u0006\u0004\b,\u0010-\u001a5\u00100\u001a\u00020.*\u00020\u00002\b\b\u0002\u0010$\u001a\u00020\u00032\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020.0)H\u0087\bø\u0001\u0000¢\u0006\u0004\b0\u00101\u001a\u0014\u00103\u001a\u000202*\u00020\u0000H\u0087\b¢\u0006\u0004\b3\u00104\u001a\u0014\u00105\u001a\u00020.*\u00020\u0000H\u0087\b¢\u0006\u0004\b5\u00106\u001a\u0014\u00107\u001a\u00020\f*\u00020\u0000H\u0087\b¢\u0006\u0004\b7\u0010\u001c\u001a0\u0010:\u001a\u00020\u0000*\u00020\u00002\u001a\u00109\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u0003080\u0010\"\u0006\u0012\u0002\b\u000308H\u0087\b¢\u0006\u0004\b:\u0010;\u001a0\u0010<\u001a\u00020\u0000*\u00020\u00002\u001a\u00109\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u0003080\u0010\"\u0006\u0012\u0002\b\u000308H\u0087\b¢\u0006\u0004\b<\u0010;\u001a/\u0010=\u001a\u00020\u0000*\u00020\u00002\u001a\u00109\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u0003080\u0010\"\u0006\u0012\u0002\b\u000308H\u0007¢\u0006\u0004\b=\u0010;\u001a0\u0010>\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00002\u0012\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00110\u0010\"\u00020\u0011H\u0087\b¢\u0006\u0004\b>\u0010\u0014\u001a&\u0010?\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\r\u001a\u00020\fH\u0087\b¢\u0006\u0004\b?\u0010\u000f\u001a\u0014\u0010A\u001a\u00020@*\u00020\u0000H\u0087\b¢\u0006\u0004\bA\u0010B\u001a2\u0010E\u001a\u0004\u0018\u00010D*\u00020\u00002\u0006\u0010C\u001a\u00020\u00032\u0012\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00150\u0010\"\u00020\u0015H\u0087\b¢\u0006\u0004\bE\u0010F\u001a:\u0010H\u001a\u00020\u0000*\u00020\u00002\u0006\u0010C\u001a\u00020\u00032\b\u0010G\u001a\u0004\u0018\u00010D2\u0012\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00150\u0010\"\u00020\u0015H\u0087\b¢\u0006\u0004\bH\u0010I\u001a6\u0010L\u001a\u0004\u0018\u00018\u0000\"\n\b\u0000\u0010K\u0018\u0001*\u00020J*\u00020\u00002\u0012\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00150\u0010\"\u00020\u0015H\u0087\b¢\u0006\u0004\bL\u0010M\u001a4\u0010N\u001a\u00028\u0000\"\n\b\u0000\u0010K\u0018\u0001*\u00020J*\u00020\u00002\u0012\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00150\u0010\"\u00020\u0015H\u0087\b¢\u0006\u0004\bN\u0010M\u001a#\u0010S\u001a\u00020R2\u0006\u0010O\u001a\u00020\u00002\n\u0010Q\u001a\u0006\u0012\u0002\b\u00030PH\u0001¢\u0006\u0004\bS\u0010T\u001a4\u0010W\u001a\u00028\u0000\"\n\b\u0000\u0010V\u0018\u0001*\u00020U*\u00020\u00002\u0012\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00150\u0010\"\u00020\u0015H\u0087\b¢\u0006\u0004\bW\u0010X\u001a>\u0010Z\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010D0Y*\u00020\u00002\u0006\u00109\u001a\u00020\u00032\u0012\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00150\u0010\"\u00020\u0015H\u0087\b¢\u0006\u0004\bZ\u0010[\u001a(\u0010]\u001a\u00020\\*\u00020\u00002\u0012\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00150\u0010\"\u00020\u0015H\u0087\b¢\u0006\u0004\b]\u0010^\u001a\u001c\u0010_\u001a\u00020\u0000*\u00020\u00002\u0006\u0010G\u001a\u00020\\H\u0087\b¢\u0006\u0004\b_\u0010`\u001a*\u0010b\u001a\u0004\u0018\u00010a*\u00020\u00002\u0012\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00150\u0010\"\u00020\u0015H\u0087\b¢\u0006\u0004\bb\u0010c\u001a\u001c\u0010d\u001a\u00020\u0000*\u00020\u00002\u0006\u0010G\u001a\u00020aH\u0087\b¢\u0006\u0004\bd\u0010e\u001a.\u0010h\u001a\b\u0012\u0004\u0012\u00020g0f*\u00020\u00002\u0012\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00150\u0010\"\u00020\u0015H\u0087\b¢\u0006\u0004\bh\u0010i\u001a\"\u0010j\u001a\u00020\u0000*\u00020\u00002\f\u0010G\u001a\b\u0012\u0004\u0012\u00020g0fH\u0087\b¢\u0006\u0004\bj\u0010k\u001a\u001c\u0010l\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0000H\u0087\b¢\u0006\u0004\bl\u0010\b\u001a8\u0010m\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00002\u001a\u00109\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u0003080\u0010\"\u0006\u0012\u0002\b\u000308H\u0087\b¢\u0006\u0004\bm\u0010n\u001a\u0014\u0010o\u001a\u00020\u0000*\u00020\u0000H\u0087\b¢\u0006\u0004\bo\u0010\u0002\u001a0\u0010p\u001a\u00020\u0000*\u00020\u00002\u001a\u00109\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u0003080\u0010\"\u0006\u0012\u0002\b\u000308H\u0087\b¢\u0006\u0004\bp\u0010;\u001aD\u0010s\u001a\u00020\u00002\n\b\u0002\u0010q\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010r\u001a\u0004\u0018\u00010\u00032\u001a\u00109\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u0003080\u0010\"\u0006\u0012\u0002\b\u000308H\u0087\b¢\u0006\u0004\bs\u0010t\u001aM\u0010v\u001a\u00020\u00002\b\u0010u\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010q\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010r\u001a\u0004\u0018\u00010\u00032\u001a\u00109\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u0003080\u0010\"\u0006\u0012\u0002\b\u000308H\u0007¢\u0006\u0004\bv\u0010w\u001a8\u0010x\u001a\u00020\u00002\n\b\u0002\u0010q\u001a\u0004\u0018\u00010\u00032\u001a\u00109\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u0003080\u0010\"\u0006\u0012\u0002\b\u000308H\u0087\b¢\u0006\u0004\bx\u0010y\u001aA\u0010z\u001a\u00020\u00002\b\u0010u\u001a\u0004\u0018\u00010\u00002\n\b\u0002\u0010q\u001a\u0004\u0018\u00010\u00032\u001a\u00109\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u0003080\u0010\"\u0006\u0012\u0002\b\u000308H\u0007¢\u0006\u0004\bz\u0010{\u001a\u001c\u0010|\u001a\u00020\u0000*\u00020\u00002\u0006\u0010!\u001a\u00020\u0000H\u0087\n¢\u0006\u0004\b|\u0010\b\u001a\u001c\u0010}\u001a\u00020\u0000*\u00020\u00002\u0006\u0010!\u001a\u00020\u0003H\u0087\n¢\u0006\u0004\b}\u0010~\u001a\u0019\u0010\u007f\u001a\u00020\u00002\u0006\u0010O\u001a\u00020\u0003H\u0087\b¢\u0006\u0005\b\u007f\u0010\u0080\u0001\u001a0\u0010\u0082\u0001\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00032\u0013\u0010\u0081\u0001\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0010\"\u00020\u0003H\u0087\b¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001\u001a\u0018\u0010\u0085\u0001\u001a\u00020\u0000*\u00030\u0084\u0001H\u0087\b¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001\u001a2\u0010\u0088\u0001\u001a\b\u0012\u0004\u0012\u00020\u00000**\u00020\u00002\u0014\u0010\u0012\u001a\u000b\u0012\u0007\b\u0001\u0012\u00030\u0087\u00010\u0010\"\u00030\u0087\u0001H\u0007¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001\u001a=\u0010\u008f\u0001\u001a\u00020.*\u00020\u00002\u000e\u0010\u008b\u0001\u001a\t\u0012\u0004\u0012\u00020\u00000\u008a\u00012\n\b\u0002\u0010\u008d\u0001\u001a\u00030\u008c\u00012\t\b\u0002\u0010\u008e\u0001\u001a\u00020\fH\u0007¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001\u001aV\u0010\u0094\u0001\u001a\u00020.*\u00020\u00002\n\b\u0002\u0010\u008d\u0001\u001a\u00030\u008c\u00012\t\b\u0002\u0010\u008e\u0001\u001a\u00020\f2\u001a\u0010\u0093\u0001\u001a\u0015\u0012\u0005\u0012\u00030\u0091\u0001\u0012\u0004\u0012\u00020.0)¢\u0006\u0003\b\u0092\u0001H\u0007\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0003 \u0001¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001\u001aB\u0010\u0096\u0001\u001a\t\u0012\u0004\u0012\u00020\u00000\u008a\u00012\u001a\u0010\u0093\u0001\u001a\u0015\u0012\u0005\u0012\u00030\u0091\u0001\u0012\u0004\u0012\u00020.0)¢\u0006\u0003\b\u0092\u0001H\u0007\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001\"!\u0010\u009a\u0001\u001a\u00020\u0003*\u00020\u00008FX\u0087\u0004¢\u0006\u000e\u0012\u0005\b\u0099\u0001\u00106\u001a\u0005\b\u0098\u0001\u0010\u0005\"!\u0010\u009d\u0001\u001a\u00020\u0003*\u00020\u00008FX\u0087\u0004¢\u0006\u000e\u0012\u0005\b\u009c\u0001\u00106\u001a\u0005\b\u009b\u0001\u0010\u0005\"!\u0010 \u0001\u001a\u00020\u0003*\u00020\u00008FX\u0087\u0004¢\u0006\u000e\u0012\u0005\b\u009f\u0001\u00106\u001a\u0005\b\u009e\u0001\u0010\u0005\"\"\u0010£\u0001\u001a\u00020\u0003*\u00020\u00008Æ\u0002X\u0087\u0004¢\u0006\u000e\u0012\u0005\b¢\u0001\u00106\u001a\u0005\b¡\u0001\u0010\u0005\"!\u0010¦\u0001\u001a\u00020\u0003*\u00020\u00008FX\u0087\u0004¢\u0006\u000e\u0012\u0005\b¥\u0001\u00106\u001a\u0005\b¤\u0001\u0010\u0005\"\"\u0010©\u0001\u001a\u00020\u0003*\u00020\u00008Æ\u0002X\u0087\u0004¢\u0006\u000e\u0012\u0005\b¨\u0001\u00106\u001a\u0005\b§\u0001\u0010\u0005\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006ª\u0001"}, d2 = {"Ljava/nio/file/Path;", "p0", "(Ljava/nio/file/Path;)Ljava/nio/file/Path;", "", "q0", "(Ljava/nio/file/Path;)Ljava/lang/String;", "base", "C1", "(Ljava/nio/file/Path;Ljava/nio/file/Path;)Ljava/nio/file/Path;", "E1", "D1", "target", "", "overwrite", "r0", "(Ljava/nio/file/Path;Ljava/nio/file/Path;Z)Ljava/nio/file/Path;", "", "Ljava/nio/file/CopyOption;", "options", "s0", "(Ljava/nio/file/Path;Ljava/nio/file/Path;[Ljava/nio/file/CopyOption;)Ljava/nio/file/Path;", "Ljava/nio/file/LinkOption;", "M0", "(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z", "y1", "p1", "l1", "r1", "(Ljava/nio/file/Path;)Z", "m1", "n1", "o1", "s1", "other", "q1", "(Ljava/nio/file/Path;Ljava/nio/file/Path;)Z", "glob", "", "t1", "(Ljava/nio/file/Path;Ljava/lang/String;)Ljava/util/List;", "T", "Lkotlin/Function1;", "Lkotlin/sequences/Sequence;", "block", "K1", "(Ljava/nio/file/Path;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "", "action", "T0", "(Ljava/nio/file/Path;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "", "Q0", "(Ljava/nio/file/Path;)J", "I0", "(Ljava/nio/file/Path;)V", "J0", "Ljava/nio/file/attribute/FileAttribute;", "attributes", "v0", "(Ljava/nio/file/Path;[Ljava/nio/file/attribute/FileAttribute;)Ljava/nio/file/Path;", "u0", "y0", "w1", "v1", "Ljava/nio/file/FileStore;", "R0", "(Ljava/nio/file/Path;)Ljava/nio/file/FileStore;", "attribute", "", "V0", "(Ljava/nio/file/Path;Ljava/lang/String;[Ljava/nio/file/LinkOption;)Ljava/lang/Object;", "value", "F1", "(Ljava/nio/file/Path;Ljava/lang/String;Ljava/lang/Object;[Ljava/nio/file/LinkOption;)Ljava/nio/file/Path;", "Ljava/nio/file/attribute/FileAttributeView;", "V", "P0", "(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Ljava/nio/file/attribute/FileAttributeView;", "O0", "path", "Ljava/lang/Class;", "attributeViewClass", "", "N0", "(Ljava/nio/file/Path;Ljava/lang/Class;)Ljava/lang/Void;", "Ljava/nio/file/attribute/BasicFileAttributes;", "A", "z1", "(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Ljava/nio/file/attribute/BasicFileAttributes;", "", "A1", "(Ljava/nio/file/Path;Ljava/lang/String;[Ljava/nio/file/LinkOption;)Ljava/util/Map;", "Ljava/nio/file/attribute/FileTime;", "c1", "(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Ljava/nio/file/attribute/FileTime;", "G1", "(Ljava/nio/file/Path;Ljava/nio/file/attribute/FileTime;)Ljava/nio/file/Path;", "Ljava/nio/file/attribute/UserPrincipal;", "h1", "(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Ljava/nio/file/attribute/UserPrincipal;", "H1", "(Ljava/nio/file/Path;Ljava/nio/file/attribute/UserPrincipal;)Ljava/nio/file/Path;", "", "Ljava/nio/file/attribute/PosixFilePermission;", "k1", "(Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Ljava/util/Set;", "I1", "(Ljava/nio/file/Path;Ljava/util/Set;)Ljava/nio/file/Path;", "x0", "z0", "(Ljava/nio/file/Path;Ljava/nio/file/Path;[Ljava/nio/file/attribute/FileAttribute;)Ljava/nio/file/Path;", "B1", "w0", "prefix", "suffix", "E0", "(Ljava/lang/String;Ljava/lang/String;[Ljava/nio/file/attribute/FileAttribute;)Ljava/nio/file/Path;", "directory", "F0", "(Ljava/nio/file/Path;Ljava/lang/String;Ljava/lang/String;[Ljava/nio/file/attribute/FileAttribute;)Ljava/nio/file/Path;", "A0", "(Ljava/lang/String;[Ljava/nio/file/attribute/FileAttribute;)Ljava/nio/file/Path;", "B0", "(Ljava/nio/file/Path;Ljava/lang/String;[Ljava/nio/file/attribute/FileAttribute;)Ljava/nio/file/Path;", "L0", "K0", "(Ljava/nio/file/Path;Ljava/lang/String;)Ljava/nio/file/Path;", "n0", "(Ljava/lang/String;)Ljava/nio/file/Path;", "subpaths", "o0", "(Ljava/lang/String;[Ljava/lang/String;)Ljava/nio/file/Path;", "Ljava/net/URI;", "J1", "(Ljava/net/URI;)Ljava/nio/file/Path;", "Lkotlin/io/path/PathWalkOption;", "Q1", "(Ljava/nio/file/Path;[Lkotlin/io/path/PathWalkOption;)Lkotlin/sequences/Sequence;", "Ljava/nio/file/FileVisitor;", "visitor", "", "maxDepth", "followLinks", "N1", "(Ljava/nio/file/Path;Ljava/nio/file/FileVisitor;IZ)V", "Lkotlin/io/path/FileVisitorBuilder;", "Lkotlin/ExtensionFunctionType;", "builderAction", "M1", "(Ljava/nio/file/Path;IZLkotlin/jvm/functions/Function1;)V", "S0", "(Lkotlin/jvm/functions/Function1;)Ljava/nio/file/FileVisitor;", "d1", "e1", "name", "f1", "g1", "nameWithoutExtension", "W0", "X0", "extension", "i1", "j1", "pathString", "a1", "b1", "invariantSeparatorsPathString", "Y0", "Z0", "invariantSeparatorsPath", "kotlin-stdlib-jdk7"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/io/path/PathsKt")
@SourceDebugExtension({"SMAP\nPathUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PathUtils.kt\nkotlin/io/path/PathsKt__PathUtilsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1195:1\n1#2:1196\n1869#3,2:1197\n*S KotlinDebug\n*F\n+ 1 PathUtils.kt\nkotlin/io/path/PathsKt__PathUtilsKt\n*L\n415#1:1197,2\n*E\n"})
public class m extends PathsKt__PathRecursiveFunctionsKt {
    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final Path A0(String str, FileAttribute<?>... attributes) throws IOException {
        Intrinsics.p(attributes, "attributes");
        Path pathCreateTempDirectory = Files.createTempDirectory(str, (FileAttribute[]) Arrays.copyOf(attributes, attributes.length));
        Intrinsics.o(pathCreateTempDirectory, "createTempDirectory(...)");
        return pathCreateTempDirectory;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final Map<String, Object> A1(Path path, String attributes, LinkOption... options) throws IOException {
        Intrinsics.p(path, "<this>");
        Intrinsics.p(attributes, "attributes");
        Intrinsics.p(options, "options");
        Map<String, Object> attributes2 = Files.readAttributes(path, attributes, (LinkOption[]) Arrays.copyOf(options, options.length));
        Intrinsics.o(attributes2, "readAttributes(...)");
        return attributes2;
    }

    @SinceKotlin(version = "1.5")
    @qd.l
    public static final Path B0(@qd.m Path path, @qd.m String str, @qd.l FileAttribute<?>... attributes) throws IOException {
        Intrinsics.p(attributes, "attributes");
        if (path != null) {
            Path pathCreateTempDirectory = Files.createTempDirectory(path, str, (FileAttribute[]) Arrays.copyOf(attributes, attributes.length));
            Intrinsics.o(pathCreateTempDirectory, "createTempDirectory(...)");
            return pathCreateTempDirectory;
        }
        Path pathCreateTempDirectory2 = Files.createTempDirectory(str, (FileAttribute[]) Arrays.copyOf(attributes, attributes.length));
        Intrinsics.o(pathCreateTempDirectory2, "createTempDirectory(...)");
        return pathCreateTempDirectory2;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final Path B1(Path path) throws IOException {
        Intrinsics.p(path, "<this>");
        Path symbolicLink = Files.readSymbolicLink(path);
        Intrinsics.o(symbolicLink, "readSymbolicLink(...)");
        return symbolicLink;
    }

    static /* synthetic */ Path C0(String str, FileAttribute[] attributes, int i10, Object obj) throws IOException {
        if ((i10 & 1) != 0) {
            str = null;
        }
        Intrinsics.p(attributes, "attributes");
        Path pathCreateTempDirectory = Files.createTempDirectory(str, (FileAttribute[]) Arrays.copyOf(attributes, attributes.length));
        Intrinsics.o(pathCreateTempDirectory, "createTempDirectory(...)");
        return pathCreateTempDirectory;
    }

    @SinceKotlin(version = "1.5")
    @qd.l
    public static final Path C1(@qd.l Path path, @qd.l Path base) {
        Intrinsics.p(path, "<this>");
        Intrinsics.p(base, "base");
        try {
            return f.f108234a.a(path, base);
        } catch (IllegalArgumentException e10) {
            throw new IllegalArgumentException(e10.getMessage() + "\nthis path: " + path + "\nbase path: " + base, e10);
        }
    }

    public static /* synthetic */ Path D0(Path path, String str, FileAttribute[] fileAttributeArr, int i10, Object obj) throws IOException {
        if ((i10 & 2) != 0) {
            str = null;
        }
        return B0(path, str, fileAttributeArr);
    }

    @qd.m
    @SinceKotlin(version = "1.5")
    public static final Path D1(@qd.l Path path, @qd.l Path base) {
        Intrinsics.p(path, "<this>");
        Intrinsics.p(base, "base");
        try {
            return f.f108234a.a(path, base);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final Path E0(String str, String str2, FileAttribute<?>... attributes) throws IOException {
        Intrinsics.p(attributes, "attributes");
        Path pathCreateTempFile = Files.createTempFile(str, str2, (FileAttribute[]) Arrays.copyOf(attributes, attributes.length));
        Intrinsics.o(pathCreateTempFile, "createTempFile(...)");
        return pathCreateTempFile;
    }

    @SinceKotlin(version = "1.5")
    @qd.l
    public static final Path E1(@qd.l Path path, @qd.l Path base) {
        Intrinsics.p(path, "<this>");
        Intrinsics.p(base, "base");
        Path pathD1 = D1(path, base);
        return pathD1 == null ? path : pathD1;
    }

    @SinceKotlin(version = "1.5")
    @qd.l
    public static final Path F0(@qd.m Path path, @qd.m String str, @qd.m String str2, @qd.l FileAttribute<?>... attributes) throws IOException {
        Intrinsics.p(attributes, "attributes");
        if (path != null) {
            Path pathCreateTempFile = Files.createTempFile(path, str, str2, (FileAttribute[]) Arrays.copyOf(attributes, attributes.length));
            Intrinsics.o(pathCreateTempFile, "createTempFile(...)");
            return pathCreateTempFile;
        }
        Path pathCreateTempFile2 = Files.createTempFile(str, str2, (FileAttribute[]) Arrays.copyOf(attributes, attributes.length));
        Intrinsics.o(pathCreateTempFile2, "createTempFile(...)");
        return pathCreateTempFile2;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final Path F1(Path path, String attribute, Object obj, LinkOption... options) throws IOException {
        Intrinsics.p(path, "<this>");
        Intrinsics.p(attribute, "attribute");
        Intrinsics.p(options, "options");
        Path attribute2 = Files.setAttribute(path, attribute, obj, (LinkOption[]) Arrays.copyOf(options, options.length));
        Intrinsics.o(attribute2, "setAttribute(...)");
        return attribute2;
    }

    static /* synthetic */ Path G0(String str, String str2, FileAttribute[] attributes, int i10, Object obj) throws IOException {
        if ((i10 & 1) != 0) {
            str = null;
        }
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        Intrinsics.p(attributes, "attributes");
        Path pathCreateTempFile = Files.createTempFile(str, str2, (FileAttribute[]) Arrays.copyOf(attributes, attributes.length));
        Intrinsics.o(pathCreateTempFile, "createTempFile(...)");
        return pathCreateTempFile;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final Path G1(Path path, FileTime value) throws IOException {
        Intrinsics.p(path, "<this>");
        Intrinsics.p(value, "value");
        Path lastModifiedTime = Files.setLastModifiedTime(path, value);
        Intrinsics.o(lastModifiedTime, "setLastModifiedTime(...)");
        return lastModifiedTime;
    }

    public static /* synthetic */ Path H0(Path path, String str, String str2, FileAttribute[] fileAttributeArr, int i10, Object obj) throws IOException {
        if ((i10 & 2) != 0) {
            str = null;
        }
        if ((i10 & 4) != 0) {
            str2 = null;
        }
        return F0(path, str, str2, fileAttributeArr);
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final Path H1(Path path, UserPrincipal value) throws IOException {
        Intrinsics.p(path, "<this>");
        Intrinsics.p(value, "value");
        Path owner = Files.setOwner(path, value);
        Intrinsics.o(owner, "setOwner(...)");
        return owner;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final void I0(Path path) throws IOException {
        Intrinsics.p(path, "<this>");
        Files.delete(path);
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final Path I1(Path path, Set<? extends PosixFilePermission> value) throws IOException {
        Intrinsics.p(path, "<this>");
        Intrinsics.p(value, "value");
        Path posixFilePermissions = Files.setPosixFilePermissions(path, value);
        Intrinsics.o(posixFilePermissions, "setPosixFilePermissions(...)");
        return posixFilePermissions;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final boolean J0(Path path) throws IOException {
        Intrinsics.p(path, "<this>");
        return Files.deleteIfExists(path);
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final Path J1(URI uri) {
        Intrinsics.p(uri, "<this>");
        Path path = Paths.get(uri);
        Intrinsics.o(path, "get(...)");
        return path;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final Path K0(Path path, String other) {
        Intrinsics.p(path, "<this>");
        Intrinsics.p(other, "other");
        Path pathResolve = path.resolve(other);
        Intrinsics.o(pathResolve, "resolve(...)");
        return pathResolve;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final <T> T K1(Path path, String glob, Function1<? super Sequence<? extends Path>, ? extends T> block) throws IOException {
        Intrinsics.p(path, "<this>");
        Intrinsics.p(glob, "glob");
        Intrinsics.p(block, "block");
        DirectoryStream<Path> directoryStreamNewDirectoryStream = Files.newDirectoryStream(path, glob);
        try {
            Intrinsics.m(directoryStreamNewDirectoryStream);
            T tInvoke = block.invoke(CollectionsKt.E1(directoryStreamNewDirectoryStream));
            CloseableKt.a(directoryStreamNewDirectoryStream, null);
            return tInvoke;
        } finally {
        }
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final Path L0(Path path, Path other) {
        Intrinsics.p(path, "<this>");
        Intrinsics.p(other, "other");
        Path pathResolve = path.resolve(other);
        Intrinsics.o(pathResolve, "resolve(...)");
        return pathResolve;
    }

    static /* synthetic */ Object L1(Path path, String glob, Function1 block, int i10, Object obj) throws IOException {
        if ((i10 & 1) != 0) {
            glob = "*";
        }
        Intrinsics.p(path, "<this>");
        Intrinsics.p(glob, "glob");
        Intrinsics.p(block, "block");
        DirectoryStream<Path> directoryStreamNewDirectoryStream = Files.newDirectoryStream(path, glob);
        try {
            Intrinsics.m(directoryStreamNewDirectoryStream);
            Object objInvoke = block.invoke(CollectionsKt.E1(directoryStreamNewDirectoryStream));
            CloseableKt.a(directoryStreamNewDirectoryStream, null);
            return objInvoke;
        } finally {
        }
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final boolean M0(Path path, LinkOption... options) {
        Intrinsics.p(path, "<this>");
        Intrinsics.p(options, "options");
        return Files.exists(path, (LinkOption[]) Arrays.copyOf(options, options.length));
    }

    @SinceKotlin(version = "2.1")
    @WasExperimental(markerClass = {ExperimentalPathApi.class})
    public static final void M1(@qd.l Path path, int i10, boolean z10, @qd.l Function1<? super FileVisitorBuilder, Unit> builderAction) throws IOException {
        Intrinsics.p(path, "<this>");
        Intrinsics.p(builderAction, "builderAction");
        N1(path, S0(builderAction), i10, z10);
    }

    @qd.l
    @PublishedApi
    public static final Void N0(@qd.l Path path, @qd.l Class<?> attributeViewClass) {
        Intrinsics.p(path, "path");
        Intrinsics.p(attributeViewClass, "attributeViewClass");
        throw new UnsupportedOperationException("The desired attribute view type " + attributeViewClass + " is not available for the file " + path + org.apache.commons.io.j.f116242a);
    }

    @SinceKotlin(version = "2.1")
    @WasExperimental(markerClass = {ExperimentalPathApi.class})
    public static final void N1(@qd.l Path path, @qd.l FileVisitor<Path> visitor, int i10, boolean z10) throws IOException {
        Intrinsics.p(path, "<this>");
        Intrinsics.p(visitor, "visitor");
        Files.walkFileTree(path, z10 ? SetsKt.f(FileVisitOption.FOLLOW_LINKS) : EmptySet.f107857a, i10, visitor);
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final <V extends FileAttributeView> V O0(Path path, LinkOption... options) {
        Intrinsics.p(path, "<this>");
        Intrinsics.p(options, "options");
        Intrinsics.P();
        throw null;
    }

    public static /* synthetic */ void O1(Path path, int i10, boolean z10, Function1 function1, int i11, Object obj) throws IOException {
        if ((i11 & 1) != 0) {
            i10 = Integer.MAX_VALUE;
        }
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        M1(path, i10, z10, function1);
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final <V extends FileAttributeView> V P0(Path path, LinkOption... options) {
        Intrinsics.p(path, "<this>");
        Intrinsics.p(options, "options");
        Intrinsics.P();
        throw null;
    }

    public static /* synthetic */ void P1(Path path, FileVisitor fileVisitor, int i10, boolean z10, int i11, Object obj) throws IOException {
        if ((i11 & 2) != 0) {
            i10 = Integer.MAX_VALUE;
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        N1(path, fileVisitor, i10, z10);
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final long Q0(Path path) throws IOException {
        Intrinsics.p(path, "<this>");
        return Files.size(path);
    }

    @SinceKotlin(version = "2.1")
    @qd.l
    @WasExperimental(markerClass = {ExperimentalPathApi.class})
    public static final Sequence<Path> Q1(@qd.l Path path, @qd.l PathWalkOption... options) {
        Intrinsics.p(path, "<this>");
        Intrinsics.p(options, "options");
        return new PathTreeWalk(path, options);
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final FileStore R0(Path path) throws IOException {
        Intrinsics.p(path, "<this>");
        FileStore fileStore = Files.getFileStore(path);
        Intrinsics.o(fileStore, "getFileStore(...)");
        return fileStore;
    }

    @SinceKotlin(version = "2.1")
    @qd.l
    @WasExperimental(markerClass = {ExperimentalPathApi.class})
    public static final FileVisitor<Path> S0(@qd.l Function1<? super FileVisitorBuilder, Unit> builderAction) {
        Intrinsics.p(builderAction, "builderAction");
        FileVisitorBuilderImpl fileVisitorBuilderImpl = new FileVisitorBuilderImpl();
        builderAction.invoke(fileVisitorBuilderImpl);
        return fileVisitorBuilderImpl.e();
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final void T0(Path path, String glob, Function1<? super Path, Unit> action) throws IOException {
        Intrinsics.p(path, "<this>");
        Intrinsics.p(glob, "glob");
        Intrinsics.p(action, "action");
        DirectoryStream<Path> directoryStreamNewDirectoryStream = Files.newDirectoryStream(path, glob);
        try {
            Intrinsics.m(directoryStreamNewDirectoryStream);
            Iterator<Path> it = directoryStreamNewDirectoryStream.iterator();
            while (it.hasNext()) {
                action.invoke(it.next());
            }
            Unit unit = Unit.f107790a;
            CloseableKt.a(directoryStreamNewDirectoryStream, null);
        } finally {
        }
    }

    static /* synthetic */ void U0(Path path, String glob, Function1 action, int i10, Object obj) throws IOException {
        if ((i10 & 1) != 0) {
            glob = "*";
        }
        Intrinsics.p(path, "<this>");
        Intrinsics.p(glob, "glob");
        Intrinsics.p(action, "action");
        DirectoryStream<Path> directoryStreamNewDirectoryStream = Files.newDirectoryStream(path, glob);
        try {
            Intrinsics.m(directoryStreamNewDirectoryStream);
            Iterator<Path> it = directoryStreamNewDirectoryStream.iterator();
            while (it.hasNext()) {
                action.invoke(it.next());
            }
            Unit unit = Unit.f107790a;
            CloseableKt.a(directoryStreamNewDirectoryStream, null);
        } finally {
        }
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final Object V0(Path path, String attribute, LinkOption... options) throws IOException {
        Intrinsics.p(path, "<this>");
        Intrinsics.p(attribute, "attribute");
        Intrinsics.p(options, "options");
        return Files.getAttribute(path, attribute, (LinkOption[]) Arrays.copyOf(options, options.length));
    }

    @qd.l
    public static final String W0(@qd.l Path path) {
        String string;
        Intrinsics.p(path, "<this>");
        Path fileName = path.getFileName();
        return (fileName == null || (string = fileName.toString()) == null) ? "" : StringsKt.N5(string, org.apache.commons.io.j.f116242a, "");
    }

    @SinceKotlin(version = "1.5")
    public static /* synthetic */ void X0(Path path) {
    }

    private static final String Y0(Path path) {
        Intrinsics.p(path, "<this>");
        return a1(path);
    }

    @SinceKotlin(version = "1.4")
    @InlineOnly
    @Deprecated(level = DeprecationLevel.ERROR, message = "Use invariantSeparatorsPathString property instead.", replaceWith = @ReplaceWith(expression = "invariantSeparatorsPathString", imports = {}))
    @ExperimentalPathApi
    public static /* synthetic */ void Z0(Path path) {
    }

    @qd.l
    public static final String a1(@qd.l Path path) {
        Intrinsics.p(path, "<this>");
        String separator = path.getFileSystem().getSeparator();
        if (Intrinsics.g(separator, "/")) {
            return path.toString();
        }
        String string = path.toString();
        Intrinsics.m(separator);
        return StringsKt.z2(string, separator, "/", false, 4, null);
    }

    @SinceKotlin(version = "1.5")
    public static /* synthetic */ void b1(Path path) {
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final FileTime c1(Path path, LinkOption... options) throws IOException {
        Intrinsics.p(path, "<this>");
        Intrinsics.p(options, "options");
        FileTime lastModifiedTime = Files.getLastModifiedTime(path, (LinkOption[]) Arrays.copyOf(options, options.length));
        Intrinsics.o(lastModifiedTime, "getLastModifiedTime(...)");
        return lastModifiedTime;
    }

    @qd.l
    public static final String d1(@qd.l Path path) {
        Intrinsics.p(path, "<this>");
        Path fileName = path.getFileName();
        String string = fileName != null ? fileName.toString() : null;
        return string == null ? "" : string;
    }

    @SinceKotlin(version = "1.5")
    public static /* synthetic */ void e1(Path path) {
    }

    @qd.l
    public static final String f1(@qd.l Path path) {
        String string;
        Intrinsics.p(path, "<this>");
        Path fileName = path.getFileName();
        return (fileName == null || (string = fileName.toString()) == null) ? "" : StringsKt.Y5(string, ".", null, 2, null);
    }

    @SinceKotlin(version = "1.5")
    public static /* synthetic */ void g1(Path path) {
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final UserPrincipal h1(Path path, LinkOption... options) throws IOException {
        Intrinsics.p(path, "<this>");
        Intrinsics.p(options, "options");
        return Files.getOwner(path, (LinkOption[]) Arrays.copyOf(options, options.length));
    }

    private static final String i1(Path path) {
        Intrinsics.p(path, "<this>");
        return path.toString();
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    public static /* synthetic */ void j1(Path path) {
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final Set<PosixFilePermission> k1(Path path, LinkOption... options) throws IOException {
        Intrinsics.p(path, "<this>");
        Intrinsics.p(options, "options");
        Set<PosixFilePermission> posixFilePermissions = Files.getPosixFilePermissions(path, (LinkOption[]) Arrays.copyOf(options, options.length));
        Intrinsics.o(posixFilePermissions, "getPosixFilePermissions(...)");
        return posixFilePermissions;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final boolean l1(Path path, LinkOption... options) {
        Intrinsics.p(path, "<this>");
        Intrinsics.p(options, "options");
        return Files.isDirectory(path, (LinkOption[]) Arrays.copyOf(options, options.length));
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final boolean m1(Path path) {
        Intrinsics.p(path, "<this>");
        return Files.isExecutable(path);
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final Path n0(String path) {
        Intrinsics.p(path, "path");
        Path path2 = Paths.get(path, new String[0]);
        Intrinsics.o(path2, "get(...)");
        return path2;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final boolean n1(Path path) throws IOException {
        Intrinsics.p(path, "<this>");
        return Files.isHidden(path);
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final Path o0(String base, String... subpaths) {
        Intrinsics.p(base, "base");
        Intrinsics.p(subpaths, "subpaths");
        Path path = Paths.get(base, (String[]) Arrays.copyOf(subpaths, subpaths.length));
        Intrinsics.o(path, "get(...)");
        return path;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final boolean o1(Path path) {
        Intrinsics.p(path, "<this>");
        return Files.isReadable(path);
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final Path p0(Path path) {
        Intrinsics.p(path, "<this>");
        Path absolutePath = path.toAbsolutePath();
        Intrinsics.o(absolutePath, "toAbsolutePath(...)");
        return absolutePath;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final boolean p1(Path path, LinkOption... options) {
        Intrinsics.p(path, "<this>");
        Intrinsics.p(options, "options");
        return Files.isRegularFile(path, (LinkOption[]) Arrays.copyOf(options, options.length));
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final String q0(Path path) {
        Intrinsics.p(path, "<this>");
        return path.toAbsolutePath().toString();
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final boolean q1(Path path, Path other) throws IOException {
        Intrinsics.p(path, "<this>");
        Intrinsics.p(other, "other");
        return Files.isSameFile(path, other);
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final Path r0(Path path, Path target, boolean z10) throws IOException {
        Intrinsics.p(path, "<this>");
        Intrinsics.p(target, "target");
        CopyOption[] copyOptionArr = z10 ? new CopyOption[]{StandardCopyOption.REPLACE_EXISTING} : new CopyOption[0];
        Path pathCopy = Files.copy(path, target, (CopyOption[]) Arrays.copyOf(copyOptionArr, copyOptionArr.length));
        Intrinsics.o(pathCopy, "copy(...)");
        return pathCopy;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final boolean r1(Path path) {
        Intrinsics.p(path, "<this>");
        return Files.isSymbolicLink(path);
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final Path s0(Path path, Path target, CopyOption... options) throws IOException {
        Intrinsics.p(path, "<this>");
        Intrinsics.p(target, "target");
        Intrinsics.p(options, "options");
        Path pathCopy = Files.copy(path, target, (CopyOption[]) Arrays.copyOf(options, options.length));
        Intrinsics.o(pathCopy, "copy(...)");
        return pathCopy;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final boolean s1(Path path) {
        Intrinsics.p(path, "<this>");
        return Files.isWritable(path);
    }

    static /* synthetic */ Path t0(Path path, Path target, boolean z10, int i10, Object obj) throws IOException {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        Intrinsics.p(path, "<this>");
        Intrinsics.p(target, "target");
        CopyOption[] copyOptionArr = z10 ? new CopyOption[]{StandardCopyOption.REPLACE_EXISTING} : new CopyOption[0];
        Path pathCopy = Files.copy(path, target, (CopyOption[]) Arrays.copyOf(copyOptionArr, copyOptionArr.length));
        Intrinsics.o(pathCopy, "copy(...)");
        return pathCopy;
    }

    @SinceKotlin(version = "1.5")
    @qd.l
    public static final List<Path> t1(@qd.l Path path, @qd.l String glob) throws IOException {
        Intrinsics.p(path, "<this>");
        Intrinsics.p(glob, "glob");
        DirectoryStream<Path> directoryStreamNewDirectoryStream = Files.newDirectoryStream(path, glob);
        try {
            Intrinsics.m(directoryStreamNewDirectoryStream);
            List<Path> listA6 = CollectionsKt.a6(directoryStreamNewDirectoryStream);
            CloseableKt.a(directoryStreamNewDirectoryStream, null);
            return listA6;
        } finally {
        }
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final Path u0(Path path, FileAttribute<?>... attributes) throws IOException {
        Intrinsics.p(path, "<this>");
        Intrinsics.p(attributes, "attributes");
        Path pathCreateDirectories = Files.createDirectories(path, (FileAttribute[]) Arrays.copyOf(attributes, attributes.length));
        Intrinsics.o(pathCreateDirectories, "createDirectories(...)");
        return pathCreateDirectories;
    }

    public static /* synthetic */ List u1(Path path, String str, int i10, Object obj) throws IOException {
        if ((i10 & 1) != 0) {
            str = "*";
        }
        return t1(path, str);
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final Path v0(Path path, FileAttribute<?>... attributes) throws IOException {
        Intrinsics.p(path, "<this>");
        Intrinsics.p(attributes, "attributes");
        Path pathCreateDirectory = Files.createDirectory(path, (FileAttribute[]) Arrays.copyOf(attributes, attributes.length));
        Intrinsics.o(pathCreateDirectory, "createDirectory(...)");
        return pathCreateDirectory;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final Path v1(Path path, Path target, boolean z10) throws IOException {
        Intrinsics.p(path, "<this>");
        Intrinsics.p(target, "target");
        CopyOption[] copyOptionArr = z10 ? new CopyOption[]{StandardCopyOption.REPLACE_EXISTING} : new CopyOption[0];
        Path pathMove = Files.move(path, target, (CopyOption[]) Arrays.copyOf(copyOptionArr, copyOptionArr.length));
        Intrinsics.o(pathMove, "move(...)");
        return pathMove;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final Path w0(Path path, FileAttribute<?>... attributes) throws IOException {
        Intrinsics.p(path, "<this>");
        Intrinsics.p(attributes, "attributes");
        Path pathCreateFile = Files.createFile(path, (FileAttribute[]) Arrays.copyOf(attributes, attributes.length));
        Intrinsics.o(pathCreateFile, "createFile(...)");
        return pathCreateFile;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final Path w1(Path path, Path target, CopyOption... options) throws IOException {
        Intrinsics.p(path, "<this>");
        Intrinsics.p(target, "target");
        Intrinsics.p(options, "options");
        Path pathMove = Files.move(path, target, (CopyOption[]) Arrays.copyOf(options, options.length));
        Intrinsics.o(pathMove, "move(...)");
        return pathMove;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final Path x0(Path path, Path target) throws IOException {
        Intrinsics.p(path, "<this>");
        Intrinsics.p(target, "target");
        Path pathCreateLink = Files.createLink(path, target);
        Intrinsics.o(pathCreateLink, "createLink(...)");
        return pathCreateLink;
    }

    static /* synthetic */ Path x1(Path path, Path target, boolean z10, int i10, Object obj) throws IOException {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        Intrinsics.p(path, "<this>");
        Intrinsics.p(target, "target");
        CopyOption[] copyOptionArr = z10 ? new CopyOption[]{StandardCopyOption.REPLACE_EXISTING} : new CopyOption[0];
        Path pathMove = Files.move(path, target, (CopyOption[]) Arrays.copyOf(copyOptionArr, copyOptionArr.length));
        Intrinsics.o(pathMove, "move(...)");
        return pathMove;
    }

    @SinceKotlin(version = "1.9")
    @qd.l
    public static final Path y0(@qd.l Path path, @qd.l FileAttribute<?>... attributes) throws IOException {
        Intrinsics.p(path, "<this>");
        Intrinsics.p(attributes, "attributes");
        Path parent = path.getParent();
        if (parent != null && !Files.isDirectory(parent, (LinkOption[]) Arrays.copyOf(new LinkOption[0], 0))) {
            try {
                FileAttribute[] fileAttributeArr = (FileAttribute[]) Arrays.copyOf(attributes, attributes.length);
                Intrinsics.o(Files.createDirectories(parent, (FileAttribute[]) Arrays.copyOf(fileAttributeArr, fileAttributeArr.length)), "createDirectories(...)");
                return path;
            } catch (FileAlreadyExistsException e10) {
                if (!Files.isDirectory(parent, (LinkOption[]) Arrays.copyOf(new LinkOption[0], 0))) {
                    throw e10;
                }
            }
        }
        return path;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final boolean y1(Path path, LinkOption... options) {
        Intrinsics.p(path, "<this>");
        Intrinsics.p(options, "options");
        return Files.notExists(path, (LinkOption[]) Arrays.copyOf(options, options.length));
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final Path z0(Path path, Path target, FileAttribute<?>... attributes) throws IOException {
        Intrinsics.p(path, "<this>");
        Intrinsics.p(target, "target");
        Intrinsics.p(attributes, "attributes");
        Path pathCreateSymbolicLink = Files.createSymbolicLink(path, target, (FileAttribute[]) Arrays.copyOf(attributes, attributes.length));
        Intrinsics.o(pathCreateSymbolicLink, "createSymbolicLink(...)");
        return pathCreateSymbolicLink;
    }

    @SinceKotlin(version = "1.5")
    @InlineOnly
    private static final <A extends BasicFileAttributes> A z1(Path path, LinkOption... options) throws IOException {
        Intrinsics.p(path, "<this>");
        Intrinsics.p(options, "options");
        Intrinsics.P();
        throw null;
    }
}