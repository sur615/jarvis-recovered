.class public final LH1/p;
.super Ld2/h;
.source "SourceFile"

# interfaces
.implements Lk2/p;


# instance fields
.field public final synthetic b:[B

.field public final synthetic c:LJ1/b;

.field public final synthetic d:Lcom/jarvis/assistant/background/JarvisConversationService;


# direct methods
.method public constructor <init>([BLJ1/b;Lcom/jarvis/assistant/background/JarvisConversationService;Lb2/d;)V
    .locals 0

    iput-object p1, p0, LH1/p;->b:[B

    iput-object p2, p0, LH1/p;->c:LJ1/b;

    iput-object p3, p0, LH1/p;->d:Lcom/jarvis/assistant/background/JarvisConversationService;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lb2/d;)Lb2/d;
    .locals 3

    new-instance p1, LH1/p;

    iget-object v0, p0, LH1/p;->c:LJ1/b;

    iget-object v1, p0, LH1/p;->d:Lcom/jarvis/assistant/background/JarvisConversationService;

    iget-object v2, p0, LH1/p;->b:[B

    invoke-direct {p1, v2, v0, v1, p2}, LH1/p;-><init>([BLJ1/b;Lcom/jarvis/assistant/background/JarvisConversationService;Lb2/d;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lt2/t;

    check-cast p2, Lb2/d;

    invoke-virtual {p0, p1, p2}, LH1/p;->create(Ljava/lang/Object;Lb2/d;)Lb2/d;

    move-result-object p1

    check-cast p1, LH1/p;

    sget-object p2, LX1/j;->a:LX1/j;

    invoke-virtual {p1, p2}, LH1/p;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    sget-object v0, Lc2/a;->b:Lc2/a;

    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    sget-object p1, Lz1/g;->a:Lz1/g;

    iget-object v0, p0, LH1/p;->b:[B

    invoke-static {v0}, Lkotlin/jvm/internal/i;->b(Ljava/lang/Object;)V

    iget-object v1, p0, LH1/p;->c:LJ1/b;

    invoke-virtual {p1, v0, v1}, Lz1/g;->c([BLJ1/b;)Lz1/h;

    move-result-object p1

    iget-boolean v0, p1, Lz1/h;->a:Z

    const-string v1, "JarvisService"

    if-nez v0, :cond_1

    iget v0, p1, Lz1/h;->b:F

    iget v2, p1, Lz1/h;->d:F

    const v3, 0x3faccccd    # 1.35f

    mul-float/2addr v3, v2

    cmpg-float v3, v0, v3

    if-gez v3, :cond_0

    goto :goto_0

    :cond_0
    iget-boolean p1, p1, Lz1/h;->e:Z

    if-eqz p1, :cond_2

    new-instance p1, Ljava/lang/StringBuilder;

    const-string v3, "EARLY voice verification FAILED: Non-owner detected (dist="

    invoke-direct {p1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v0, ", thr="

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v1, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_1

    :cond_1
    :goto_0
    iget-object v0, p0, LH1/p;->d:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    iput-wide v2, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->x:J

    iget-object v0, p0, LH1/p;->d:Lcom/jarvis/assistant/background/JarvisConversationService;

    const/4 v2, 0x1

    iput-boolean v2, v0, Lcom/jarvis/assistant/background/JarvisConversationService;->w:Z

    iget v0, p1, Lz1/h;->b:F

    iget p1, p1, Lz1/h;->c:I

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "EARLY voice verification PASSED: Owner confirmed during speech (dist="

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v0, ", sim="

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, "%)"

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v1, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    iget-object p1, p0, LH1/p;->d:Lcom/jarvis/assistant/background/JarvisConversationService;

    invoke-virtual {p1, v2}, Lcom/jarvis/assistant/background/JarvisConversationService;->d0(Z)V

    :cond_2
    :goto_1
    sget-object p1, LX1/j;->a:LX1/j;

    return-object p1
.end method
