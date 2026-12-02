.class public final Lw2/a;
.super Ld2/c;
.source "SourceFile"


# instance fields
.field public b:Lx2/w;

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ll0/d;

.field public e:I


# direct methods
.method public constructor <init>(Ll0/d;Ld2/c;)V
    .locals 0

    iput-object p1, p0, Lw2/a;->d:Ll0/d;

    invoke-direct {p0, p2}, Ld2/c;-><init>(Lb2/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lw2/a;->c:Ljava/lang/Object;

    iget p1, p0, Lw2/a;->e:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lw2/a;->e:I

    iget-object p1, p0, Lw2/a;->d:Ll0/d;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, Ll0/d;->h(Lw2/e;Lb2/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
