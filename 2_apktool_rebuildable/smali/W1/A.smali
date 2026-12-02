.class public final LW1/A;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final k:LU0/e;

.field public static volatile l:LW1/A;


# instance fields
.field public final a:LU0/e;

.field public final b:LW1/d;

.field public c:I

.field public d:Ljava/lang/String;

.field public e:I

.field public f:J

.field public g:F

.field public h:F

.field public i:Ljava/lang/String;

.field public j:LB1/p;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LU0/e;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LW1/A;->k:LU0/e;

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    new-instance v0, LU0/e;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, LW1/A;->a:LU0/e;

    sget-object v0, LW1/d;->s:LU0/e;

    invoke-virtual {v0}, LU0/e;->p()LW1/d;

    move-result-object v0

    iput-object v0, p0, LW1/A;->b:LW1/d;

    const-string v0, ""

    iput-object v0, p0, LW1/A;->d:Ljava/lang/String;

    const/high16 v1, -0x40800000    # -1.0f

    iput v1, p0, LW1/A;->g:F

    iput v1, p0, LW1/A;->h:F

    iput-object v0, p0, LW1/A;->i:Ljava/lang/String;

    return-void
.end method

.method public static final a(LW1/A;Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;)Ljava/lang/String;
    .locals 3

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->D()Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object p1

    if-nez p1, :cond_0

    const-string p0, "Screen empty or not accessible."

    goto :goto_1

    :cond_0
    iget-object p0, p0, LW1/A;->a:LU0/e;

    invoke-virtual {p0, p1}, LU0/e;->B(Landroid/view/accessibility/AccessibilityNodeInfo;)Ljava/util/List;

    move-result-object p0

    sget-object v0, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->v:LU0/e;

    invoke-static {}, LU0/e;->s()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_1

    const-string v1, "\n[SYSTEM NOTICE: Detected incoming SMS/Notification OTP: \'"

    const-string v2, "\' (available for auto-entry)]"

    invoke-static {v1, v0, v2}, LC1/a;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    :cond_1
    const-string v0, ""

    :goto_0
    invoke-static {p1, p0}, LU0/e;->o(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/util/List;)Ljava/lang/String;

    move-result-object p0

    invoke-static {p0, v0}, Lt/a;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    :goto_1
    return-object p0
.end method

.method public static final b(LW1/A;Ld2/c;)Ljava/lang/Object;
    .locals 4

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    instance-of v0, p1, LW1/h;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, LW1/h;

    iget v1, v0, LW1/h;->e:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LW1/h;->e:I

    goto :goto_0

    :cond_0
    new-instance v0, LW1/h;

    invoke-direct {v0, p0, p1}, LW1/h;-><init>(LW1/A;Ld2/c;)V

    :goto_0
    iget-object p1, v0, LW1/h;->c:Ljava/lang/Object;

    sget-object v1, Lc2/a;->b:Lc2/a;

    iget v2, v0, LW1/h;->e:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p0, v0, LW1/h;->b:LW1/A;

    :try_start_0
    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception p0

    goto :goto_2

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    :try_start_1
    sget-object p1, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->v:LU0/e;

    iput-object p0, v0, LW1/h;->b:LW1/A;

    iput v3, v0, LW1/h;->e:I

    const/16 v2, 0x4b

    invoke-virtual {p1, v2, v0}, LU0/e;->d(ILd2/c;)Ljava/io/Serializable;

    move-result-object p1

    if-ne p1, v1, :cond_3

    goto :goto_4

    :cond_3
    :goto_1
    check-cast p1, [B

    if-nez p1, :cond_4

    iget-object p0, p0, LW1/A;->b:LW1/d;

    const/16 p1, 0x46

    invoke-virtual {p0, p1}, LW1/d;->a(I)[B

    move-result-object p1

    :cond_4
    if-eqz p1, :cond_8

    sget-object p0, Lcom/jarvis/assistant/background/JarvisConversationService;->C0:Lcom/jarvis/assistant/background/JarvisConversationService;

    sget-object p0, Lcom/jarvis/assistant/background/JarvisConversationService;->C0:Lcom/jarvis/assistant/background/JarvisConversationService;

    if-nez p0, :cond_5

    goto :goto_3

    :cond_5
    iget-object p0, p0, Lcom/jarvis/assistant/background/JarvisConversationService;->i:LM1/c;

    if-nez p0, :cond_6

    goto :goto_3

    :cond_6
    sget-object v0, LW1/d;->s:LU0/e;

    invoke-virtual {v0}, LU0/e;->p()LW1/d;

    move-result-object v0

    iget-object v0, v0, LW1/d;->h:Ll0/d;

    iget-object v0, v0, Ll0/d;->c:Ljava/lang/Object;

    check-cast v0, Lw2/n;

    check-cast v0, Lw2/v;

    invoke-virtual {v0}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_8

    invoke-virtual {p0}, LM1/c;->d()Z

    move-result v0

    if-eqz v0, :cond_8

    array-length v0, p1

    if-nez v0, :cond_7

    goto :goto_3

    :cond_7
    invoke-virtual {p0, p1}, LM1/c;->g([B)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_3

    :goto_2
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p0

    new-instance p1, Ljava/lang/StringBuilder;

    const-string v0, "Failed dispatching immediate frame: "

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    const-string p1, "VisualTaskOrchestrator"

    invoke-static {p1, p0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    :cond_8
    :goto_3
    sget-object v1, LX1/j;->a:LX1/j;

    :goto_4
    return-object v1
.end method

.method public static final synthetic c(LW1/A;)LU0/e;
    .locals 0

    iget-object p0, p0, LW1/A;->a:LU0/e;

    return-object p0
.end method

.method public static final synthetic d(LW1/A;)F
    .locals 0

    iget p0, p0, LW1/A;->g:F

    return p0
.end method

.method public static final synthetic e(LW1/A;)F
    .locals 0

    iget p0, p0, LW1/A;->h:F

    return p0
.end method

.method public static final synthetic f(LW1/A;)LB1/p;
    .locals 0

    iget-object p0, p0, LW1/A;->j:LB1/p;

    return-object p0
.end method

.method public static final synthetic g(LW1/A;)Ljava/lang/String;
    .locals 0

    iget-object p0, p0, LW1/A;->i:Ljava/lang/String;

    return-object p0
.end method

.method public static final synthetic h(LW1/A;)LW1/d;
    .locals 0

    iget-object p0, p0, LW1/A;->b:LW1/d;

    return-object p0
.end method

.method public static final i(LW1/A;LW1/f;)Z
    .locals 4

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, LW1/f;->f()Ljava/lang/String;

    move-result-object p0

    sget-object v0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    const-string v1, "ROOT"

    const-string v2, "toLowerCase(...)"

    invoke-static {v0, v1, p0, v0, v2}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    iget-object v1, p1, LW1/f;->e:Ljava/lang/String;

    invoke-virtual {v1, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v2, v1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object p1, p1, LW1/f;->c:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object p1

    invoke-static {v2, p1}, Lkotlin/jvm/internal/i;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "more options"

    const/4 v2, 0x0

    invoke-static {p1, v0, v2}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v3

    if-nez v3, :cond_0

    const-string v3, "customize and control"

    invoke-static {p1, v3, v2}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result p1

    if-nez p1, :cond_0

    invoke-static {p0, v0, v2}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result p0

    if-nez p0, :cond_0

    const-string p0, "menu_button"

    invoke-static {v1, p0, v2}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result p0

    if-nez p0, :cond_0

    const-string p0, "more_menu"

    invoke-static {v1, p0, v2}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result p0

    if-nez p0, :cond_0

    const-string p0, "overflow"

    invoke-static {v1, p0, v2}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result p0

    if-eqz p0, :cond_1

    :cond_0
    const/4 v2, 0x1

    :cond_1
    return v2
.end method

.method public static final j(LW1/A;Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;)Z
    .locals 4

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->D()Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    invoke-virtual {p1}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->D()Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->getPackageName()Ljava/lang/CharSequence;

    move-result-object p1

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    if-nez p1, :cond_2

    :cond_1
    const-string p1, ""

    :cond_2
    const-string v2, "chrome"

    const/4 v3, 0x1

    invoke-static {p1, v2, v3}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v2

    if-nez v2, :cond_3

    const-string v2, "browser"

    invoke-static {p1, v2, v3}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result p1

    if-nez p1, :cond_3

    goto :goto_0

    :cond_3
    iget-object p0, p0, LW1/A;->a:LU0/e;

    invoke-virtual {p0, v0}, LU0/e;->B(Landroid/view/accessibility/AccessibilityNodeInfo;)Ljava/util/List;

    move-result-object p0

    invoke-static {p0}, LU0/e;->y(Ljava/util/List;)Z

    move-result v1

    :goto_0
    return v1
.end method

.method public static final k(LW1/A;Ljava/lang/String;Ljava/lang/String;)Z
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-nez p2, :cond_0

    const-string p2, ""

    :cond_0
    const-string p0, " "

    invoke-static {p1, p0, p2}, Lt/a;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    sget-object p1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    const-string p2, "ROOT"

    const-string v0, "toLowerCase(...)"

    invoke-static {p1, p2, p0, p1, v0}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    const-string p1, "clear search"

    const/4 p2, 0x0

    invoke-static {p0, p1, p2}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result p1

    if-nez p1, :cond_1

    const-string p1, "clear query"

    invoke-static {p0, p1, p2}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result p1

    if-nez p1, :cond_1

    const-string p1, "clear text"

    invoke-static {p0, p1, p2}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result p1

    if-nez p1, :cond_1

    const-string p1, "clear input"

    invoke-static {p0, p1, p2}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result p0

    if-eqz p0, :cond_2

    :cond_1
    const/4 p2, 0x1

    :cond_2
    return p2
.end method

.method public static final l(LW1/A;Ljava/lang/String;Ljava/lang/String;)Z
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-nez p2, :cond_0

    const-string p2, ""

    :cond_0
    const-string p0, " "

    invoke-static {p1, p0, p2}, Lt/a;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    sget-object p1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    const-string p2, "ROOT"

    const-string v0, "toLowerCase(...)"

    invoke-static {p1, p2, p0, p1, v0}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    const-string p1, "pay"

    const/4 p2, 0x0

    invoke-static {p0, p1, p2}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result p1

    if-nez p1, :cond_1

    const-string p1, "payment"

    invoke-static {p0, p1, p2}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result p1

    if-nez p1, :cond_1

    const-string p1, "delete all"

    invoke-static {p0, p1, p2}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result p1

    if-nez p1, :cond_1

    const-string p1, "factory reset"

    invoke-static {p0, p1, p2}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result p1

    if-nez p1, :cond_1

    const-string p1, "format"

    invoke-static {p0, p1, p2}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result p1

    if-nez p1, :cond_1

    const-string p1, "purchase"

    invoke-static {p0, p1, p2}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result p1

    if-nez p1, :cond_1

    const-string p1, "transfer money"

    invoke-static {p0, p1, p2}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result p1

    if-nez p1, :cond_1

    const-string p1, "send money"

    invoke-static {p0, p1, p2}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result p0

    if-eqz p0, :cond_2

    :cond_1
    const/4 p2, 0x1

    :cond_2
    return p2
.end method

.method public static final m(LW1/A;Ljava/lang/String;)Z
    .locals 2

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object p0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    const-string v0, "ROOT"

    const-string v1, "toLowerCase(...)"

    invoke-static {p0, v0, p1, p0, v1}, LC1/a;->q(Ljava/util/Locale;Ljava/lang/String;Ljava/lang/String;Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    const-string p1, "switch"

    const/4 v0, 0x0

    invoke-static {p0, p1, v0}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result p1

    if-nez p1, :cond_0

    const-string p1, "toggle"

    invoke-static {p0, p1, v0}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result p1

    if-nez p1, :cond_0

    const-string p1, "enable"

    invoke-static {p0, p1, v0}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result p1

    if-nez p1, :cond_0

    const-string p1, "disable"

    invoke-static {p0, p1, v0}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result p1

    if-nez p1, :cond_0

    const-string p1, "turn on"

    invoke-static {p0, p1, v0}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result p1

    if-nez p1, :cond_0

    const-string p1, "turn off"

    invoke-static {p0, p1, v0}, Ls2/j;->G0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result p0

    if-eqz p0, :cond_1

    :cond_0
    const/4 v0, 0x1

    :cond_1
    return v0
.end method

.method public static final n(LW1/A;Ljava/lang/String;Lk2/a;Ld2/h;)Ljava/lang/Object;
    .locals 2

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object p0, LB1/n;->a:LB1/n;

    new-instance v0, LW1/s;

    const/4 v1, 0x0

    invoke-direct {v0, p2, v1}, LW1/s;-><init>(Lk2/a;Lb2/d;)V

    invoke-virtual {p0, p1, v0, p3}, LB1/n;->e(Ljava/lang/String;Lk2/l;Ld2/c;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic o(LW1/A;F)V
    .locals 0

    iput p1, p0, LW1/A;->g:F

    return-void
.end method

.method public static final synthetic p(LW1/A;F)V
    .locals 0

    iput p1, p0, LW1/A;->h:F

    return-void
.end method

.method public static final synthetic q(LW1/A;J)V
    .locals 0

    iput-wide p1, p0, LW1/A;->f:J

    return-void
.end method

.method public static r(LW1/A;Ljava/lang/String;Ljava/lang/String;LW1/w;)Ljava/lang/Object;
    .locals 14

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, Lt2/C;->b:LA2/d;

    new-instance v13, LW1/m;

    const/4 v12, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    move-object v1, v13

    move-object/from16 v2, p2

    move-object v3, p0

    move-object v4, p1

    invoke-direct/range {v1 .. v12}, LW1/m;-><init>(Ljava/lang/String;LW1/A;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;ZZLjava/lang/Integer;ZLb2/d;)V

    move-object/from16 v1, p3

    invoke-static {v0, v13, v1}, Lt2/v;->y(Lb2/i;Lk2/p;Lb2/d;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public static u(Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;Ljava/lang/String;)V
    .locals 2

    invoke-virtual {p0}, Lcom/jarvis/assistant/automation/accessibility/JarvisAccessibilityService;->D()Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object p0

    sget-object v0, LB1/n;->a:LB1/n;

    invoke-static {p0}, LK2/d;->m(Landroid/view/accessibility/AccessibilityNodeInfo;)LB1/p;

    move-result-object v1

    if-eqz p0, :cond_0

    invoke-virtual {p0}, Landroid/view/accessibility/AccessibilityNodeInfo;->getPackageName()Ljava/lang/CharSequence;

    move-result-object p0

    if-eqz p0, :cond_0

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    invoke-virtual {v0, v1, p0, p1}, LB1/n;->k(LB1/p;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final s(Ljava/lang/String;LH1/A;)Ljava/lang/Object;
    .locals 3

    sget-object v0, Lt2/C;->b:LA2/d;

    new-instance v1, LW1/n;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2, p1}, LW1/n;-><init>(LW1/A;Lb2/d;Ljava/lang/String;)V

    invoke-static {v0, v1, p2}, Lt2/v;->y(Lb2/i;Lk2/p;Lb2/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final t(Ld2/c;)Ljava/lang/Object;
    .locals 3

    sget-object v0, Lt2/C;->b:LA2/d;

    new-instance v1, LW1/r;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, LW1/r;-><init>(LW1/A;Lb2/d;)V

    invoke-static {v0, v1, p1}, Lt2/v;->y(Lb2/i;Lk2/p;Lb2/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final v(Ljava/lang/String;LH1/A;)Ljava/lang/Object;
    .locals 3

    sget-object v0, Lt2/C;->b:LA2/d;

    new-instance v1, LW1/w;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2, p1}, LW1/w;-><init>(LW1/A;Lb2/d;Ljava/lang/String;)V

    invoke-static {v0, v1, p2}, Lt2/v;->y(Lb2/i;Lk2/p;Lb2/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final w(LB1/p;Ljava/lang/String;JLd2/h;)Ljava/lang/Object;
    .locals 9

    sget-object v0, Lt2/C;->b:LA2/d;

    new-instance v8, LW1/z;

    const/4 v7, 0x0

    move-object v1, v8

    move-wide v2, p3

    move-object v4, p0

    move-object v5, p2

    move-object v6, p1

    invoke-direct/range {v1 .. v7}, LW1/z;-><init>(JLW1/A;Ljava/lang/String;LB1/p;Lb2/d;)V

    invoke-static {v0, v8, p5}, Lt2/v;->y(Lb2/i;Lk2/p;Lb2/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
