.class public final LA1/g;
.super Ld2/h;
.source "SourceFile"

# interfaces
.implements Lk2/p;


# instance fields
.field public b:I

.field public final synthetic c:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;


# direct methods
.method public constructor <init>(Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;Lb2/d;)V
    .locals 0

    iput-object p1, p0, LA1/g;->c:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lb2/d;)Lb2/d;
    .locals 1

    new-instance p1, LA1/g;

    iget-object v0, p0, LA1/g;->c:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    invoke-direct {p1, v0, p2}, LA1/g;-><init>(Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;Lb2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lt2/t;

    check-cast p2, Lb2/d;

    invoke-virtual {p0, p1, p2}, LA1/g;->create(Ljava/lang/Object;Lb2/d;)Lb2/d;

    move-result-object p1

    check-cast p1, LA1/g;

    sget-object p2, LX1/j;->a:LX1/j;

    invoke-virtual {p1, p2}, LA1/g;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    sget-object v0, Lc2/a;->b:Lc2/a;

    iget v1, p0, LA1/g;->b:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    goto :goto_1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    iget-object p1, p0, LA1/g;->c:Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;

    iput v2, p0, LA1/g;->b:I

    new-instance v1, Lt2/g;

    invoke-static {p0}, LK2/d;->S(Lb2/d;)Lb2/d;

    move-result-object v3

    invoke-direct {v1, v2, v3}, Lt2/g;-><init>(ILb2/d;)V

    invoke-virtual {v1}, Lt2/g;->r()V

    new-instance v2, LA1/f;

    invoke-direct {v2, v1}, LA1/f;-><init>(Lt2/g;)V

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v4, 0x1e

    const/4 v5, 0x0

    if-lt v3, v4, :cond_2

    :try_start_0
    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor()Ljava/util/concurrent/ExecutorService;

    move-result-object v3

    new-instance v4, LA1/m;

    invoke-direct {v4, v2}, LA1/m;-><init>(LA1/f;)V

    invoke-static {p1, v3, v4}, LA1/a;->u(Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;Ljava/util/concurrent/ExecutorService;Landroid/accessibilityservice/AccessibilityService$TakeScreenshotCallback;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "takeScreenshot exception: "

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v3, "JarvisAccessibility"

    invoke-static {v3, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    invoke-virtual {v2, v5}, LA1/f;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_2
    invoke-virtual {v2, v5}, LA1/f;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :goto_0
    invoke-virtual {v1}, Lt2/g;->q()Ljava/lang/Object;

    move-result-object p1

    sget-object v1, Lc2/a;->b:Lc2/a;

    if-ne p1, v0, :cond_3

    return-object v0

    :cond_3
    :goto_1
    return-object p1
.end method
