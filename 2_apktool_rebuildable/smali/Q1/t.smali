.class public final LQ1/t;
.super Landroid/webkit/WebViewClient;
.source "SourceFile"


# instance fields
.field public final synthetic a:LQ1/v;


# direct methods
.method public constructor <init>(LQ1/v;)V
    .locals 0

    iput-object p1, p0, LQ1/t;->a:LQ1/v;

    invoke-direct {p0}, Landroid/webkit/WebViewClient;-><init>()V

    return-void
.end method


# virtual methods
.method public final onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V
    .locals 2

    invoke-super {p0, p1, p2}, Landroid/webkit/WebViewClient;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V

    iget-object p1, p0, LQ1/t;->a:LQ1/v;

    const/4 p2, 0x1

    iput-boolean p2, p1, LQ1/v;->X:Z

    iget-object v0, p1, LQ1/v;->Z:Ljava/lang/String;

    if-nez v0, :cond_0

    invoke-virtual {p1}, LQ1/v;->S()LJ1/b;

    move-result-object v0

    invoke-virtual {v0}, LJ1/b;->c()Ljava/lang/String;

    move-result-object v0

    :cond_0
    iget-object v1, p1, LQ1/v;->a0:Ljava/lang/String;

    if-nez v1, :cond_1

    invoke-virtual {p1}, LQ1/v;->S()LJ1/b;

    move-result-object v1

    invoke-virtual {v1}, LJ1/b;->d()Ljava/lang/String;

    move-result-object v1

    :cond_1
    invoke-virtual {p1, v0, v1}, LQ1/v;->X(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v0, p1, LQ1/v;->Y:Ljava/lang/String;

    if-nez v0, :cond_6

    invoke-virtual {p1}, LQ1/v;->T()LQ1/V;

    move-result-object v0

    iget-object v0, v0, LQ1/V;->e:Ll0/d;

    iget-object v0, v0, Ll0/d;->c:Ljava/lang/Object;

    check-cast v0, Lw2/n;

    check-cast v0, Lw2/v;

    invoke-virtual {v0}, Lw2/v;->f()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/jarvis/assistant/data/model/ConversationState;

    sget-object v1, LQ1/s;->a:[I

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    aget v0, v1, v0

    if-eq v0, p2, :cond_5

    const/4 p2, 0x2

    if-eq v0, p2, :cond_4

    const/4 p2, 0x3

    if-eq v0, p2, :cond_3

    const/4 p2, 0x4

    if-ne v0, p2, :cond_2

    const-string v0, "idle"

    goto :goto_0

    :cond_2
    new-instance p1, LX1/b;

    invoke-direct {p1}, Ljava/lang/RuntimeException;-><init>()V

    throw p1

    :cond_3
    const-string v0, "thinking"

    goto :goto_0

    :cond_4
    const-string v0, "speaking"

    goto :goto_0

    :cond_5
    const-string v0, "listening"

    :cond_6
    :goto_0
    invoke-virtual {p1, v0}, LQ1/v;->W(Ljava/lang/String;)V

    return-void
.end method
