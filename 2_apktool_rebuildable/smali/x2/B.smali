.class public final Lx2/B;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lb2/d;
.implements Ld2/d;


# instance fields
.field public final b:Lb2/d;

.field public final c:Lb2/i;


# direct methods
.method public constructor <init>(Lb2/d;Lb2/i;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lx2/B;->b:Lb2/d;

    iput-object p2, p0, Lx2/B;->c:Lb2/i;

    return-void
.end method


# virtual methods
.method public final getCallerFrame()Ld2/d;
    .locals 2

    iget-object v0, p0, Lx2/B;->b:Lb2/d;

    instance-of v1, v0, Ld2/d;

    if-eqz v1, :cond_0

    check-cast v0, Ld2/d;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return-object v0
.end method

.method public final getContext()Lb2/i;
    .locals 1

    iget-object v0, p0, Lx2/B;->c:Lb2/i;

    return-object v0
.end method

.method public final resumeWith(Ljava/lang/Object;)V
    .locals 1

    iget-object v0, p0, Lx2/B;->b:Lb2/d;

    invoke-interface {v0, p1}, Lb2/d;->resumeWith(Ljava/lang/Object;)V

    return-void
.end method
