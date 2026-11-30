CREATE DATABASE RadioRecreio;
USE RadioRecreio;


CREATE TABLE MusicaRecreio (
    id BIGINT IDENTITY(1,1) PRIMARY KEY,
    titulo VARCHAR(255) NOT NULL,
    artista VARCHAR(255) NOT NULL,
    linkPlataforma VARCHAR(500) NOT NULL,
    duracaoSegundos FLOAT NOT NULL,
    totalVotos INT NOT NULL,
    statusVotacao VARCHAR(30) NOT NULL
);

--consulta, música mais votada

create procedure sp_ConsultarMusicasMaisVotadas
as begin
    select id, titulo, artista, totalVotos, duracaoSegundos, linkPlataforma from MusicaRecreio where statusVotacao = 'ABERTA' and totalVotos = (select max(totalVotos) from MusicaRecreio where statusVotacao = 'ABERTA')
end;
exec sp_ConsultarMusicasMaisVotadas;

--adicionar música

create procedure sp_AdicionarMusica
    @TituloMusica varchar(100),
    @ArtistaMusica varchar(100),
    @LinkPlataforma varchar(300),
    @DuracaoSegundos FLOAT,
    @TotalVotos int,
    @StatusVotacao varchar(30)
as begin
    insert into MusicaRecreio (titulo, artista, linkPlataforma, duracaoSegundos, totalVotos, statusVotacao) values (@TituloMusica, @ArtistaMusica, @LinkPlataforma, @DuracaoSegundos, @TotalVotos, @StatusVotacao);
end;
exec sp_AdicionarMusica
    @TituloMusica = 'TITULO',
    @ArtistaMusica = 'ARTISTA',
    @LinkPlataforma = 'http',
    @DuracaoSegundos = 123.5,
    @TotalVotos = 12,
    @StatusVotacao = 'ABERTA'

--atualizar status da música mais votada
create procedure sp_atualizarStatusVotacao
    @id BIGINT,
    @novoStatus VARCHAR(30)
AS
BEGIN
    UPDATE MusicaRecreio
    SET statusVotacao = @novoStatus
    where id = @id;
END;

exec sp_atualizarStatusVotacao 1, 'ENCERRADO';

create procedure sp_ExibirTotalDeVotosCada
AS BEGIN
    select titulo, artista, totalVotos from MusicaRecreio order by totalVotos desc;
end;

exec sp_ExibirTotalDeVotosCada;

