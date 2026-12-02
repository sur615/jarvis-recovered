.class public final LI1/m;
.super Ld2/c;
.source "SourceFile"


# instance fields
.field public b:Lh1/o;

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:Lh1/o;

.field public e:I


# direct methods
.method public constructor <init>(Lh1/o;Ld2/c;)V
    .locals 0

    iput-object p1, p0, LI1/m;->d:Lh1/o;

    invoke-direct {p0, p2}, Ld2/c;-><init>(Lb2/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LI1/m;->c:Ljava/lang/Object;

    iget p1, p0, LI1/m;->e:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LI1/m;->e:I

    iget-object p1, p0, LI1/m;->d:Lh1/o;

    invoke-virtual {p1, p0}, Lh1/o;->f(Ld2/c;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
