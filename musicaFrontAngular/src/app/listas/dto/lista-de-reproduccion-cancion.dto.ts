import { CancionDto } from '../../canciones/dto/cancion.dto';

export interface ListaDeReproduccionCancionDto {
  id?: number;
  nombre: string;
  descripcion: string;
  canciones: CancionDto[];
}
