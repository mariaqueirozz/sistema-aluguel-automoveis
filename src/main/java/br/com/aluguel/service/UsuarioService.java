
package br.com.aluguel.service;

import br.com.aluguel.model.Agente;
import br.com.aluguel.model.Cliente;
import br.com.aluguel.model.Usuario;
import br.com.aluguel.repository.AgenteRepository;
import br.com.aluguel.repository.ClienteRepository;
import br.com.aluguel.repository.UsuarioRepository;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final ClienteRepository clienteRepository;
    private final AgenteRepository agenteRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${app.agente-cadastro-chave:}")
    private String chaveAgente;

    public UsuarioService(
            UsuarioRepository usuarioRepository,
            ClienteRepository clienteRepository,
            AgenteRepository agenteRepository,
            PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.clienteRepository = clienteRepository;
        this.agenteRepository = agenteRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public void cadastrarCliente(String cpf, String email, String senha) {

        String emailNormalizado = email.trim().toLowerCase();

        if (usuarioRepository.existsByEmail(emailNormalizado)) {
            throw new IllegalArgumentException("Este e-mail já possui uma conta.");
        }

        Cliente cliente = clienteRepository.findByCpf(cpf.trim())
                .orElseThrow(() -> new IllegalArgumentException(
                        "Não existe cliente cadastrado com esse CPF."));

        if (usuarioRepository.existsByPessoaIdAndTipo(cliente.getId(), "CLIENTE")) {
            throw new IllegalArgumentException("Este cliente já possui uma conta.");
        }

        validarSenha(senha);

        Usuario usuario = new Usuario();
        usuario.setEmail(emailNormalizado);
        usuario.setSenha(passwordEncoder.encode(senha));
        usuario.setTipo("CLIENTE");
        usuario.setPessoaId(cliente.getId());
        usuario.setAtivo(true);

        usuarioRepository.save(usuario);
    }

    public void cadastrarAgente(
            String cnpj,
            String email,
            String senha,
            String chave) {

        if (chaveAgente == null || chaveAgente.isBlank()
                || !chaveAgente.equals(chave)) {
            throw new IllegalArgumentException("Chave de autorização inválida.");
        }

        String emailNormalizado = email.trim().toLowerCase();

        if (usuarioRepository.existsByEmail(emailNormalizado)) {
            throw new IllegalArgumentException("Este e-mail já possui uma conta.");
        }

        Agente agente = agenteRepository.findByCnpj(cnpj.trim())
                .orElseThrow(() -> new IllegalArgumentException(
                        "Não existe agente cadastrado com esse CNPJ."));

        if (usuarioRepository.existsByPessoaIdAndTipo(agente.getId(), "AGENTE")) {
            throw new IllegalArgumentException("Este agente já possui uma conta.");
        }

        validarSenha(senha);

        Usuario usuario = new Usuario();
        usuario.setEmail(emailNormalizado);
        usuario.setSenha(passwordEncoder.encode(senha));
        usuario.setTipo("AGENTE");
        usuario.setPessoaId(agente.getId());
        usuario.setAtivo(true);

        usuarioRepository.save(usuario);
    }

    private void validarSenha(String senha) {
        if (senha == null || senha.length() < 6) {
            throw new IllegalArgumentException(
                    "A senha deve ter pelo menos 6 caracteres.");
        }
    }
}
