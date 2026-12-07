package com.hjq.xtoast;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.SystemClock;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.hjq.xtoast.XToast;
import com.hjq.xtoast.draggable.BaseDraggable;
import com.hjq.xtoast.draggable.MovingDraggable;

/* JADX INFO: loaded from: classes5.dex */
public class XToast<X extends XToast<?>> implements Runnable {
    private static final Handler HANDLER = new Handler(Looper.getMainLooper());
    private Context mContext;
    private ViewGroup mDecorView;
    private BaseDraggable mDraggable;
    private int mDuration;
    private ActivityLifecycle mLifecycle;
    private OnLifecycle mListener;
    private boolean mShowing;
    private WindowManager mWindowManager;
    private WindowManager.LayoutParams mWindowParams;

    public interface OnClickListener<V extends View> {
        void onClick(XToast<?> xToast, V v10);
    }

    public interface OnLifecycle {
        default void onDismiss(XToast<?> xToast) {
        }

        default void onRecycler(XToast<?> xToast) {
        }

        default void onShow(XToast<?> xToast) {
        }
    }

    public interface OnLongClickListener<V extends View> {
        boolean onLongClick(XToast<?> xToast, V v10);
    }

    public interface OnTouchListener<V extends View> {
        boolean onTouch(XToast<?> xToast, V v10, MotionEvent motionEvent);
    }

    public XToast(Activity activity) {
        this((Context) activity);
        if ((activity.getWindow().getAttributes().flags & 1024) != 0 || (activity.getWindow().getDecorView().getSystemUiVisibility() & 4) != 0) {
            addWindowFlags(1024);
        }
        this.mLifecycle = new ActivityLifecycle(this, activity);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X addWindowFlags(int i10) {
        WindowManager.LayoutParams layoutParams = this.mWindowParams;
        layoutParams.flags = i10 | layoutParams.flags;
        update();
        return this;
    }

    public void cancel() {
        if (this.mShowing) {
            try {
                try {
                    ActivityLifecycle activityLifecycle = this.mLifecycle;
                    if (activityLifecycle != null) {
                        activityLifecycle.unregister();
                    }
                    this.mWindowManager.removeViewImmediate(this.mDecorView);
                    removeCallbacks(this);
                    OnLifecycle onLifecycle = this.mListener;
                    if (onLifecycle != null) {
                        onLifecycle.onDismiss(this);
                    }
                    this.mShowing = false;
                } catch (Throwable th) {
                    this.mShowing = false;
                    throw th;
                }
            } catch (IllegalArgumentException e10) {
                e = e10;
                e.printStackTrace();
                this.mShowing = false;
            } catch (IllegalStateException e11) {
                e = e11;
                e.printStackTrace();
                this.mShowing = false;
            } catch (NullPointerException e12) {
                e = e12;
                e.printStackTrace();
                this.mShowing = false;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X clearWindowFlags(int i10) {
        WindowManager.LayoutParams layoutParams = this.mWindowParams;
        layoutParams.flags = (~i10) & layoutParams.flags;
        update();
        return this;
    }

    public <V extends View> V findViewById(int i10) {
        return (V) this.mDecorView.findViewById(i10);
    }

    public View getContentView() {
        if (this.mDecorView.getChildCount() == 0) {
            return null;
        }
        return this.mDecorView.getChildAt(0);
    }

    public Context getContext() {
        return this.mContext;
    }

    public View getDecorView() {
        return this.mDecorView;
    }

    public Handler getHandler() {
        return HANDLER;
    }

    public WindowManager getWindowManager() {
        return this.mWindowManager;
    }

    public WindowManager.LayoutParams getWindowParams() {
        return this.mWindowParams;
    }

    public boolean hasWindowFlags(int i10) {
        return (i10 & this.mWindowParams.flags) != 0;
    }

    public boolean isShowing() {
        return this.mShowing;
    }

    public boolean post(Runnable runnable) {
        return postDelayed(runnable, 0L);
    }

    public boolean postAtTime(Runnable runnable, long j10) {
        return HANDLER.postAtTime(runnable, this, j10);
    }

    public boolean postDelayed(Runnable runnable, long j10) {
        if (j10 < 0) {
            j10 = 0;
        }
        return postAtTime(runnable, SystemClock.uptimeMillis() + j10);
    }

    public void recycle() {
        if (isShowing()) {
            cancel();
        }
        OnLifecycle onLifecycle = this.mListener;
        if (onLifecycle != null) {
            onLifecycle.onRecycler(this);
        }
        this.mListener = null;
        this.mContext = null;
        this.mDecorView = null;
        this.mWindowManager = null;
        this.mWindowParams = null;
        this.mLifecycle = null;
        this.mDraggable = null;
    }

    public void removeCallbacks(Runnable runnable) {
        HANDLER.removeCallbacks(runnable);
    }

    public void removeCallbacksAndMessages() {
        HANDLER.removeCallbacksAndMessages(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        cancel();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setAnimStyle(int i10) {
        this.mWindowParams.windowAnimations = i10;
        update();
        return this;
    }

    public X setBackground(int i10, int i11) {
        return (X) setBackground(i10, this.mContext.getDrawable(i11));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setBackgroundDimAmount(float f10) {
        if (f10 < 0.0f || f10 > 1.0f) {
            throw new IllegalArgumentException("are you ok?");
        }
        this.mWindowParams.dimAmount = f10;
        if (f10 != 0.0f) {
            addWindowFlags(2);
        } else {
            clearWindowFlags(2);
        }
        update();
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setBitmapFormat(int i10) {
        this.mWindowParams.format = i10;
        update();
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setBlurBehindRadius(int i10) {
        if (Build.VERSION.SDK_INT >= 31) {
            this.mWindowParams.setBlurBehindRadius(i10);
            addWindowFlags(4);
            update();
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setButtonBrightness(float f10) {
        this.mWindowParams.buttonBrightness = f10;
        update();
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setColorMode(int i10) {
        this.mWindowParams.setColorMode(i10);
        update();
        return this;
    }

    public X setContentView(int i10) {
        return (X) setContentView(LayoutInflater.from(this.mContext).inflate(i10, this.mDecorView, false));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setDecorView(ViewGroup viewGroup) {
        this.mDecorView = viewGroup;
        return this;
    }

    public X setDraggable() {
        return (X) setDraggable(new MovingDraggable());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setDuration(int i10) {
        this.mDuration = i10;
        if (isShowing() && this.mDuration != 0) {
            removeCallbacks(this);
            postDelayed(this, this.mDuration);
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setGravity(int i10) {
        this.mWindowParams.gravity = i10;
        update();
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setHeight(int i10) {
        View childAt;
        ViewGroup.LayoutParams layoutParams;
        this.mWindowParams.height = i10;
        if (this.mDecorView.getChildCount() > 0 && (layoutParams = (childAt = this.mDecorView.getChildAt(0)).getLayoutParams()) != null && layoutParams.height != i10) {
            layoutParams.height = i10;
            childAt.setLayoutParams(layoutParams);
        }
        update();
        return this;
    }

    public X setHint(int i10, int i11) {
        return (X) setHint(i10, this.mContext.getResources().getString(i11));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setHintColor(int i10, int i11) {
        ((TextView) findViewById(i10)).setHintTextColor(i11);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setHorizontalMargin(float f10) {
        this.mWindowParams.horizontalMargin = f10;
        update();
        return this;
    }

    public X setImageDrawable(int i10, int i11) {
        return (X) setImageDrawable(i10, this.mContext.getDrawable(i11));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setLayoutInDisplayCutoutMode(int i10) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.mWindowParams.layoutInDisplayCutoutMode = i10;
            update();
        }
        return this;
    }

    public X setOnClickListener(OnClickListener<? extends View> onClickListener) {
        return (X) setOnClickListener(this.mDecorView, onClickListener);
    }

    public X setOnLongClickListener(OnLongClickListener<? extends View> onLongClickListener) {
        return (X) setOnLongClickListener(this.mDecorView, onLongClickListener);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setOnToastLifecycle(OnLifecycle onLifecycle) {
        this.mListener = onLifecycle;
        return this;
    }

    public X setOnTouchListener(OnTouchListener<? extends View> onTouchListener) {
        return (X) setOnTouchListener(this.mDecorView, onTouchListener);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setOutsideTouchable(boolean z10) {
        if (z10) {
            addWindowFlags(40);
        } else {
            clearWindowFlags(40);
        }
        update();
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setPreferredDisplayModeId(int i10) {
        this.mWindowParams.preferredDisplayModeId = i10;
        update();
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setPreferredRefreshRate(float f10) {
        this.mWindowParams.preferredRefreshRate = f10;
        update();
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setScreenBrightness(float f10) {
        this.mWindowParams.screenBrightness = f10;
        update();
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setScreenOrientation(int i10) {
        this.mWindowParams.screenOrientation = i10;
        update();
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setSoftInputMode(int i10) {
        this.mWindowParams.softInputMode = i10;
        clearWindowFlags(8);
        update();
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setSystemUiVisibility(int i10) {
        this.mWindowParams.systemUiVisibility = i10;
        update();
        return this;
    }

    public X setText(int i10) {
        return (X) setText(android.R.id.message, i10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setTextColor(int i10, int i11) {
        ((TextView) findViewById(i10)).setTextColor(i11);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setVerticalMargin(float f10) {
        this.mWindowParams.verticalMargin = f10;
        update();
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setVerticalWeight(float f10) {
        this.mWindowParams.verticalWeight = f10;
        update();
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setVisibility(int i10, int i11) {
        findViewById(i10).setVisibility(i11);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setWidth(int i10) {
        View childAt;
        ViewGroup.LayoutParams layoutParams;
        this.mWindowParams.width = i10;
        if (this.mDecorView.getChildCount() > 0 && (layoutParams = (childAt = this.mDecorView.getChildAt(0)).getLayoutParams()) != null && layoutParams.width != i10) {
            layoutParams.width = i10;
            childAt.setLayoutParams(layoutParams);
        }
        update();
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setWindowAlpha(float f10) {
        this.mWindowParams.alpha = f10;
        update();
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setWindowFlags(int i10) {
        this.mWindowParams.flags = i10;
        update();
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setWindowParams(WindowManager.LayoutParams layoutParams) {
        this.mWindowParams = layoutParams;
        update();
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setWindowTitle(CharSequence charSequence) {
        this.mWindowParams.setTitle(charSequence);
        update();
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setWindowToken(IBinder iBinder) {
        this.mWindowParams.token = iBinder;
        update();
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setWindowType(int i10) {
        this.mWindowParams.type = i10;
        update();
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setXOffset(int i10) {
        this.mWindowParams.x = i10;
        update();
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setYOffset(int i10) {
        this.mWindowParams.y = i10;
        update();
        return this;
    }

    public void show() {
        if (this.mDecorView.getChildCount() == 0 || this.mWindowParams == null) {
            throw new IllegalArgumentException("WindowParams and view cannot be empty");
        }
        if (this.mShowing) {
            update();
            return;
        }
        Context context = this.mContext;
        if ((context instanceof Activity) && (((Activity) context).isFinishing() || ((Activity) this.mContext).isDestroyed())) {
            return;
        }
        try {
            if (this.mDecorView.getParent() != null) {
                this.mWindowManager.removeViewImmediate(this.mDecorView);
            }
            this.mWindowManager.addView(this.mDecorView, this.mWindowParams);
            this.mShowing = true;
            if (this.mDuration != 0) {
                removeCallbacks(this);
                postDelayed(this, this.mDuration);
            }
            BaseDraggable baseDraggable = this.mDraggable;
            if (baseDraggable != null) {
                baseDraggable.start(this);
            }
            ActivityLifecycle activityLifecycle = this.mLifecycle;
            if (activityLifecycle != null) {
                activityLifecycle.register();
            }
            OnLifecycle onLifecycle = this.mListener;
            if (onLifecycle != null) {
                onLifecycle.onShow(this);
            }
        } catch (WindowManager.BadTokenException e10) {
            e = e10;
            e.printStackTrace();
        } catch (IllegalArgumentException e11) {
            e = e11;
            e.printStackTrace();
        } catch (IllegalStateException e12) {
            e = e12;
            e.printStackTrace();
        } catch (NullPointerException e13) {
            e = e13;
            e.printStackTrace();
        }
    }

    public void showAsDropDown(View view) {
        showAsDropDown(view, 80);
    }

    public void startActivity(Class<? extends Activity> cls) {
        startActivity(new Intent(this.mContext, cls));
    }

    public void update() {
        if (isShowing()) {
            this.mWindowManager.updateViewLayout(this.mDecorView, this.mWindowParams);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setContentView(View view) {
        int i10;
        if (this.mDecorView.getChildCount() > 0) {
            this.mDecorView.removeAllViews();
        }
        this.mDecorView.addView(view);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.topMargin = 0;
            marginLayoutParams.bottomMargin = 0;
            marginLayoutParams.leftMargin = 0;
            marginLayoutParams.rightMargin = 0;
        }
        WindowManager.LayoutParams layoutParams2 = this.mWindowParams;
        if (layoutParams2.gravity == 0) {
            if (layoutParams instanceof FrameLayout.LayoutParams) {
                int i11 = ((FrameLayout.LayoutParams) layoutParams).gravity;
                if (i11 != -1) {
                    layoutParams2.gravity = i11;
                }
            } else if ((layoutParams instanceof LinearLayout.LayoutParams) && (i10 = ((LinearLayout.LayoutParams) layoutParams).gravity) != -1) {
                layoutParams2.gravity = i10;
            }
            if (layoutParams2.gravity == 0) {
                layoutParams2.gravity = 17;
            }
        }
        if (layoutParams != null) {
            int i12 = layoutParams2.width;
            if (i12 == -2 && layoutParams2.height == -2) {
                layoutParams2.width = layoutParams.width;
                layoutParams2.height = layoutParams.height;
            } else {
                layoutParams.width = i12;
                layoutParams.height = layoutParams2.height;
            }
        }
        update();
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setDraggable(BaseDraggable baseDraggable) {
        clearWindowFlags(16);
        clearWindowFlags(512);
        this.mDraggable = baseDraggable;
        if (isShowing()) {
            update();
            this.mDraggable.start(this);
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setHint(int i10, CharSequence charSequence) {
        ((TextView) findViewById(i10)).setHint(charSequence);
        return this;
    }

    public X setOnClickListener(int i10, OnClickListener<? extends View> onClickListener) {
        return (X) setOnClickListener(findViewById(i10), onClickListener);
    }

    public X setOnLongClickListener(int i10, OnLongClickListener<? extends View> onLongClickListener) {
        return (X) setOnLongClickListener(findViewById(i10), onLongClickListener);
    }

    public X setOnTouchListener(int i10, OnTouchListener<? extends View> onTouchListener) {
        return (X) setOnTouchListener(findViewById(i10), onTouchListener);
    }

    public X setText(int i10, int i11) {
        return (X) setText(i10, this.mContext.getResources().getString(i11));
    }

    public void showAsDropDown(View view, int i10) {
        showAsDropDown(view, i10, 0, 0);
    }

    public void startActivity(Intent intent) {
        if (!(this.mContext instanceof Activity)) {
            intent.addFlags(268435456);
        }
        this.mContext.startActivity(intent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private X setOnClickListener(View view, OnClickListener<? extends View> onClickListener) {
        clearWindowFlags(16);
        view.setClickable(true);
        view.setOnClickListener(new ViewClickWrapper(this, onClickListener));
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private X setOnLongClickListener(View view, OnLongClickListener<? extends View> onLongClickListener) {
        clearWindowFlags(16);
        view.setClickable(true);
        view.setOnLongClickListener(new ViewLongClickWrapper(this, onLongClickListener));
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private X setOnTouchListener(View view, OnTouchListener<? extends View> onTouchListener) {
        clearWindowFlags(16);
        view.setEnabled(true);
        view.setOnTouchListener(new ViewTouchWrapper(this, onTouchListener));
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setBackground(int i10, Drawable drawable) {
        findViewById(i10).setBackground(drawable);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setImageDrawable(int i10, Drawable drawable) {
        ((ImageView) findViewById(i10)).setImageDrawable(drawable);
        return this;
    }

    public X setText(CharSequence charSequence) {
        return (X) setText(android.R.id.message, charSequence);
    }

    public void showAsDropDown(View view, int i10, int i11, int i12) {
        if (this.mDecorView.getChildCount() != 0 && this.mWindowParams != null) {
            int absoluteGravity = Gravity.getAbsoluteGravity(i10, view.getResources().getConfiguration().getLayoutDirection());
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            Rect rect = new Rect();
            view.getWindowVisibleDisplayFrame(rect);
            WindowManager.LayoutParams layoutParams = this.mWindowParams;
            layoutParams.gravity = 8388659;
            int i13 = (iArr[0] - rect.left) + i11;
            layoutParams.x = i13;
            layoutParams.y = (iArr[1] - rect.top) + i12;
            if ((absoluteGravity & 3) == 3) {
                int width = this.mDecorView.getWidth();
                if (width == 0) {
                    width = this.mDecorView.getMeasuredWidth();
                }
                if (width == 0) {
                    this.mDecorView.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                    width = this.mDecorView.getMeasuredWidth();
                }
                this.mWindowParams.x -= width;
            } else if ((absoluteGravity & 5) == 5) {
                layoutParams.x = view.getWidth() + i13;
            }
            if ((absoluteGravity & 48) == 48) {
                int height = this.mDecorView.getHeight();
                if (height == 0) {
                    height = this.mDecorView.getMeasuredHeight();
                }
                if (height == 0) {
                    this.mDecorView.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                    height = this.mDecorView.getMeasuredHeight();
                }
                this.mWindowParams.y -= height;
            } else if ((absoluteGravity & 80) == 80) {
                WindowManager.LayoutParams layoutParams2 = this.mWindowParams;
                layoutParams2.y = view.getHeight() + layoutParams2.y;
            }
            show();
            return;
        }
        throw new IllegalArgumentException("WindowParams and view cannot be empty");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public X setText(int i10, CharSequence charSequence) {
        ((TextView) findViewById(i10)).setText(charSequence);
        return this;
    }

    public XToast(Application application) {
        this((Context) application);
        setWindowType(2038);
    }

    private XToast(Context context) {
        this.mContext = context;
        this.mDecorView = new WindowLayout(context);
        this.mWindowManager = (WindowManager) context.getSystemService("window");
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.mWindowParams = layoutParams;
        layoutParams.height = -2;
        layoutParams.width = -2;
        layoutParams.format = -3;
        layoutParams.windowAnimations = android.R.style.Animation.Toast;
        layoutParams.packageName = context.getPackageName();
        this.mWindowParams.flags = 40;
    }
}