.class public final LR1/f;
.super Ld2/h;
.source "SourceFile"

# interfaces
.implements Lk2/p;


# instance fields
.field public synthetic b:Ljava/lang/Object;

.field public final synthetic c:Lcom/jarvis/assistant/ui/memory/MemoryActivity;


# direct methods
.method public constructor <init>(Lcom/jarvis/assistant/ui/memory/MemoryActivity;Lb2/d;)V
    .locals 0

    iput-object p1, p0, LR1/f;->c:Lcom/jarvis/assistant/ui/memory/MemoryActivity;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Ld2/h;-><init>(ILb2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lb2/d;)Lb2/d;
    .locals 2

    new-instance v0, LR1/f;

    iget-object v1, p0, LR1/f;->c:Lcom/jarvis/assistant/ui/memory/MemoryActivity;

    invoke-direct {v0, v1, p2}, LR1/f;-><init>(Lcom/jarvis/assistant/ui/memory/MemoryActivity;Lb2/d;)V

    iput-object p1, v0, LR1/f;->b:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Ljava/util/List;

    check-cast p2, Lb2/d;

    invoke-virtual {p0, p1, p2}, LR1/f;->create(Ljava/lang/Object;Lb2/d;)Lb2/d;

    move-result-object p1

    check-cast p1, LR1/f;

    sget-object p2, LX1/j;->a:LX1/j;

    invoke-virtual {p1, p2}, LR1/f;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    sget-object v0, Lc2/a;->b:Lc2/a;

    invoke-static {p1}, LS2/a;->P(Ljava/lang/Object;)V

    iget-object p1, p0, LR1/f;->b:Ljava/lang/Object;

    check-cast p1, Ljava/util/List;

    iget-object v0, p0, LR1/f;->c:Lcom/jarvis/assistant/ui/memory/MemoryActivity;

    iput-object p1, v0, Lcom/jarvis/assistant/ui/memory/MemoryActivity;->E:Ljava/util/List;

    invoke-virtual {v0}, Lcom/jarvis/assistant/ui/memory/MemoryActivity;->v()V

    sget-object p1, LX1/j;->a:LX1/j;

    return-object p1
.end method
