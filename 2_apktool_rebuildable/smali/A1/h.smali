.class public final LA1/h;
.super Ld2/c;
.source "SourceFile"


# instance fields
.field public b:I

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:LU0/e;

.field public e:I


# direct methods
.method public constructor <init>(LU0/e;Ld2/c;)V
    .locals 0

    iput-object p1, p0, LA1/h;->d:LU0/e;

    invoke-direct {p0, p2}, Ld2/c;-><init>(Lb2/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LA1/h;->c:Ljava/lang/Object;

    iget p1, p0, LA1/h;->e:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LA1/h;->e:I

    iget-object p1, p0, LA1/h;->d:LU0/e;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, LU0/e;->d(ILd2/c;)Ljava/io/Serializable;

    move-result-object p1

    return-object p1
.end method
