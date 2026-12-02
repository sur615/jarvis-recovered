.class public Ly2/t;
.super Lt2/a;
.source "SourceFile"

# interfaces
.implements Ld2/d;


# instance fields
.field public final e:Lb2/d;


# direct methods
.method public constructor <init>(Lb2/d;Lb2/i;)V
    .locals 1

    const/4 v0, 0x1

    invoke-direct {p0, p2, v0}, Lt2/a;-><init>(Lb2/i;Z)V

    iput-object p1, p0, Ly2/t;->e:Lb2/d;

    return-void
.end method


# virtual methods
.method public final G()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public final getCallerFrame()Ld2/d;
    .locals 2

    iget-object v0, p0, Ly2/t;->e:Lb2/d;

    instance-of v1, v0, Ld2/d;

    if-eqz v1, :cond_0

    check-cast v0, Ld2/d;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return-object v0
.end method

.method public m(Ljava/lang/Object;)V
    .locals 1

    iget-object v0, p0, Ly2/t;->e:Lb2/d;

    invoke-static {v0}, LK2/d;->S(Lb2/d;)Lb2/d;

    move-result-object v0

    invoke-static {p1}, Lt2/v;->r(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {v0, p1}, Ly2/a;->i(Lb2/d;Ljava/lang/Object;)V

    return-void
.end method

.method public n(Ljava/lang/Object;)V
    .locals 1

    iget-object v0, p0, Ly2/t;->e:Lb2/d;

    invoke-static {p1}, Lt2/v;->r(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    invoke-interface {v0, p1}, Lb2/d;->resumeWith(Ljava/lang/Object;)V

    return-void
.end method
