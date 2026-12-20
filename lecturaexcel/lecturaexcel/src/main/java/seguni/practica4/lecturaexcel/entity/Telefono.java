package seguni.practica4.lecturaexcel.entity;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name="TELEFONO")
public class Telefono implements Serializable{

	private static final long serialVersionUID = -7248025016137788133L;

	@SequenceGenerator(
			name = "telefono_sq",
			sequenceName = "SQ_ID_TELEFONO",
			allocationSize = 1
			)
	@Id
	@GeneratedValue(
			strategy = GenerationType.SEQUENCE,
			generator = "telefono_sq"
			)
	@Column(name="ID")
	private Long id;
	
	@Column(name="TELEFONO")
	private String numTelefono;
	
	@ManyToOne
	@JoinColumn(name="ID_CLIENTE", referencedColumnName="ID", nullable=false)
	private Cliente cliente;
}
